package com.github.computerhuis.huishub.cdm.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import com.github.computerhuis.huishub.cdm.view.TimesheetOverview;

@Repository
public class TimesheetOverviewRepository {

    private static final String SELECT_COLUMNS = """
            SELECT person_id AS personId, activity_id AS activityId, registered, unregistered,
                   first_name AS firstName, infix, last_name AS lastName
            FROM timesheet_overview
            """;

    private final JdbcClient jdbcClient;

    public TimesheetOverviewRepository(final JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public Page<TimesheetOverview> findAll(final Pageable pageable) {
        final List<TimesheetOverview> entries = jdbcClient.sql(SELECT_COLUMNS + """
                        ORDER BY registered DESC, person_id DESC
                        LIMIT :limit OFFSET :offset
                        """)
                .param("limit", pageable.getPageSize())
                .param("offset", pageable.getOffset())
                .query(TimesheetOverview.class)
                .list();
        final long total = jdbcClient.sql("SELECT COUNT(*) FROM timesheet_overview")
                .query(Long.class)
                .single();
        return new PageImpl<>(entries, pageable, total);
    }

    public Page<TimesheetOverview> findByPersonId(final long personId, final Pageable pageable) {
        final List<TimesheetOverview> entries = jdbcClient.sql(SELECT_COLUMNS + """
                        WHERE person_id = :personId
                        ORDER BY registered DESC
                        LIMIT :limit OFFSET :offset
                        """)
                .param("personId", personId)
                .param("limit", pageable.getPageSize())
                .param("offset", pageable.getOffset())
                .query(TimesheetOverview.class)
                .list();
        final long total = jdbcClient.sql("SELECT COUNT(*) FROM timesheet_overview WHERE person_id = :personId")
                .param("personId", personId)
                .query(Long.class)
                .single();
        return new PageImpl<>(entries, pageable, total);
    }
}
