package com.github.computerhuis.huishub.cdm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.computerhuis.huishub.cdm.view.TicketLogOverview;
import com.github.computerhuis.huishub.cdm.view.TicketLogOverviewPrimaryKey;

public interface TicketLogOverviewRepository extends JpaRepository<TicketLogOverview, TicketLogOverviewPrimaryKey> {
    // https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html

    List<TicketLogOverview> findByTicketIdOrderByDateDesc(Long ticketId);
}
