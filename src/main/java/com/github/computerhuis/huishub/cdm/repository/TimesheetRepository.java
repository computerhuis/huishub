package com.github.computerhuis.huishub.cdm.repository;

import com.github.computerhuis.huishub.cdm.model.Timesheet;
import com.github.computerhuis.huishub.cdm.model.TimesheetPrimaryKey;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TimesheetRepository extends JpaRepository<Timesheet, TimesheetPrimaryKey> {
    // https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html
}
