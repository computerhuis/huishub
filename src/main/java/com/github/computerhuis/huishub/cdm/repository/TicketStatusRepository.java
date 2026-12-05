package com.github.computerhuis.huishub.cdm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.computerhuis.huishub.cdm.model.TicketStatus;
import com.github.computerhuis.huishub.cdm.model.TicketStatusPrimaryKey;

public interface TicketStatusRepository extends JpaRepository<TicketStatus, TicketStatusPrimaryKey> {
    // https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html

    List<TicketStatus> findByTicketId(Long ticketId);
}
