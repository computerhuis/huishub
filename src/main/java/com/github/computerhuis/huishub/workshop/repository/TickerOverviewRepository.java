package com.github.computerhuis.huishub.workshop.repository;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.ListCrudRepository;

import com.github.computerhuis.huishub.workshop.model.TicketOverview;

import java.util.List;

public interface TickerOverviewRepository extends ListCrudRepository<TicketOverview, Long> {

    @Query("SELECT t.* FROM ticket_overview t WHERE status != 'CLOSED'")
    List<TicketOverview> getActiveTickets();

}
