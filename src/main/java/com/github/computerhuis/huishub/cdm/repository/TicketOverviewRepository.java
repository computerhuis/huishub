package com.github.computerhuis.huishub.cdm.repository;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.github.computerhuis.huishub.cdm.view.TicketOverview;

public interface TicketOverviewRepository extends JpaRepository<TicketOverview, Long> {
    // https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html

    @Query(nativeQuery = true, value = "SELECT * FROM ticket_overview WHERE status != 'CLOSED'")
    List<TicketOverview> getActiveTickets();

    List<TicketOverview> findByEquipmentIdIn(Collection<Long> equipmentIds);
}
