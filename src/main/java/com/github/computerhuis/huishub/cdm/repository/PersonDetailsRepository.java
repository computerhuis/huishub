package com.github.computerhuis.huishub.cdm.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.github.computerhuis.huishub.cdm.model.PersonDetails;

@Repository
public class PersonDetailsRepository {

    private static final String SELECT_COLUMNS = """
            SELECT p.id, p.initials, p.first_name AS firstName, p.infix, p.last_name AS lastName,
                   p.date_of_birth AS dateOfBirth, p.email, p.mobile, p.telephone,
                   p.postal_code AS postalCode, p.street, p.house_number AS houseNumber,
                   p.house_number_addition AS houseNumberAddition, p.city, p.comments,
                   p.registered, p.unregistered,
                   EXISTS (SELECT 1 FROM person_roles r
                           WHERE r.person_id = p.id AND r.authority = 'ROLE_VOLUNTEER') AS volunteer,
                   EXISTS (SELECT 1 FROM person_roles r
                           WHERE r.person_id = p.id AND r.authority = 'ROLE_ADMIN') AS admin
            FROM persons p
            """;

    private static final RowMapper<PersonDetails> PERSON_ROW_MAPPER =
            (resultSet, rowNum) -> mapPerson(resultSet);

    private final JdbcClient jdbcClient;
    private final SimpleJdbcInsert personInsert;

    public PersonDetailsRepository(final JdbcClient jdbcClient, final JdbcTemplate jdbcTemplate) {
        this.jdbcClient = jdbcClient;
        this.personInsert = new SimpleJdbcInsert(jdbcTemplate)
                .withTableName("persons")
                .usingGeneratedKeyColumns("id");
    }

    public Page<PersonDetails> findAll(final Pageable pageable) {
        final List<PersonDetails> people = jdbcClient.sql(SELECT_COLUMNS + """
                        ORDER BY p.id DESC
                        LIMIT :limit OFFSET :offset
                        """)
                .param("limit", pageable.getPageSize())
                .param("offset", pageable.getOffset())
                .query(PERSON_ROW_MAPPER)
                .list();
        final long total = jdbcClient.sql("SELECT COUNT(*) FROM persons")
                .query(Long.class)
                .single();
        return new PageImpl<>(people, pageable, total);
    }

    public Optional<PersonDetails> findById(final long id) {
        return jdbcClient.sql(SELECT_COLUMNS + " WHERE p.id = :id")
                .param("id", id)
                .query(PERSON_ROW_MAPPER)
                .optional();
    }

    public Page<PersonDetails> search(final String firstName, final String lastName, final Pageable pageable) {
        final List<String> predicates = new ArrayList<>();
        final MapSqlParameterSource parameters = new MapSqlParameterSource()
                .addValue("limit", pageable.getPageSize())
                .addValue("offset", pageable.getOffset());
        if (firstName != null && !firstName.isBlank()) {
            predicates.add("LOWER(p.first_name) LIKE LOWER(:firstName)");
            parameters.addValue("firstName", "%%%s%%".formatted(firstName.trim()));
        }
        if (lastName != null && !lastName.isBlank()) {
            predicates.add("LOWER(p.last_name) LIKE LOWER(:lastName)");
            parameters.addValue("lastName", "%%%s%%".formatted(lastName.trim()));
        }

        if (predicates.isEmpty()) {
            return Page.empty(pageable);
        }

        final String whereClause = " WHERE (" + String.join(" OR ", predicates) + ")";
        final List<PersonDetails> people = jdbcClient.sql(SELECT_COLUMNS + whereClause + """
                        ORDER BY p.last_name, p.first_name
                        LIMIT :limit OFFSET :offset
                        """)
                .paramSource(parameters)
                .query(PERSON_ROW_MAPPER)
                .list();
        final long total = jdbcClient.sql("SELECT COUNT(*) FROM persons p" + whereClause)
                .paramSource(parameters)
                .query(Long.class)
                .single();
        return new PageImpl<>(people, pageable, total);
    }

    private static PersonDetails mapPerson(final ResultSet resultSet) throws SQLException {
        return new PersonDetails(
                resultSet.getObject("id", Long.class),
                resultSet.getString("initials"),
                resultSet.getString("firstName"),
                resultSet.getString("infix"),
                resultSet.getString("lastName"),
                resultSet.getObject("dateOfBirth", LocalDate.class),
                resultSet.getString("email"),
                resultSet.getString("mobile"),
                resultSet.getString("telephone"),
                resultSet.getString("postalCode"),
                resultSet.getString("street"),
                resultSet.getObject("houseNumber", Integer.class),
                resultSet.getString("houseNumberAddition"),
                resultSet.getString("city"),
                resultSet.getString("comments"),
                resultSet.getObject("registered", LocalDateTime.class),
                resultSet.getObject("unregistered", LocalDateTime.class),
                resultSet.getBoolean("volunteer"),
                resultSet.getBoolean("admin"));
    }

    @Transactional
    public PersonDetails save(final PersonDetails person, final LocalDateTime registered) {
        final MapSqlParameterSource values = new MapSqlParameterSource()
                .addValue("initials", person.initials())
                .addValue("first_name", person.firstName())
                .addValue("infix", person.infix())
                .addValue("last_name", person.lastName())
                .addValue("date_of_birth", person.dateOfBirth())
                .addValue("email", person.email())
                .addValue("mobile", person.mobile())
                .addValue("telephone", person.telephone())
                .addValue("postal_code", person.postalCode())
                .addValue("street", person.street())
                .addValue("house_number", person.houseNumber())
                .addValue("house_number_addition", person.houseNumberAddition())
                .addValue("city", person.city())
                .addValue("comments", person.comments())
                .addValue("registered", registered)
                .addValue("unregistered", person.unregistered());

        final long id;
        if (person.id() == null) {
            final Map<String, Object> insertValues = new HashMap<>(values.getValues());
            id = personInsert.executeAndReturnKey(insertValues).longValue();
        } else {
            values.addValue("id", person.id());
            final int updated = jdbcClient.sql("""
                            UPDATE persons SET initials = :initials, first_name = :first_name, infix = :infix,
                                last_name = :last_name, date_of_birth = :date_of_birth, email = :email,
                                mobile = :mobile, telephone = :telephone, postal_code = :postal_code,
                                street = :street, house_number = :house_number,
                                house_number_addition = :house_number_addition, city = :city,
                                comments = :comments, registered = :registered, unregistered = :unregistered
                            WHERE id = :id
                            """)
                    .paramSource(values)
                    .update();
            if (updated > 1 || updated == 0 && findById(person.id()).isEmpty()) {
                throw new IllegalStateException("Expected to update one person, updated " + updated);
            }
            id = person.id();
        }

        return findById(id).orElseThrow(() -> new IllegalStateException("Saved person could not be reloaded"));
    }
}
