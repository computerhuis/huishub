package com.github.computerhuis.huishub.security.repository;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.Repository;

import com.github.computerhuis.huishub.cdm.enumeration.SecurityRoleType;
import com.github.computerhuis.huishub.security.model.User;

import java.util.List;

public interface UserRepository extends Repository<User, Long> {

    @Query("SELECT p.* FROM persons p JOIN person_roles pr ON pr.person_id = p.id WHERE pr.authority = :role AND p.passhash IS NOT NULL ORDER BY p.first_name")
    List<User> findBUsers(SecurityRoleType role);
}
