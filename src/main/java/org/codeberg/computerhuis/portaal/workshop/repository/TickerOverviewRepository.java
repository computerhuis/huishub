package org.codeberg.computerhuis.portaal.workshop.repository;

import org.codeberg.computerhuis.portaal.workshop.model.TicketOverview;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.ListCrudRepository;

import java.util.List;

public interface TickerOverviewRepository extends ListCrudRepository<TicketOverview, Long> {

    @Query("SELECT t.* FROM ticket_overview t WHERE status != 'CLOSED'")
    List<TicketOverview> getActiveTickets();

}
