package com.github.computerhuis.huishub.cdm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.computerhuis.huishub.cdm.model.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    // https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html
}
