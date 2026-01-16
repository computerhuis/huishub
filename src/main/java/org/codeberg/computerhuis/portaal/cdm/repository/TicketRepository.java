package org.codeberg.computerhuis.portaal.cdm.repository;

import org.codeberg.computerhuis.portaal.cdm.model.Ticket;
import org.springframework.data.repository.ListCrudRepository;

public interface TicketRepository extends ListCrudRepository<Ticket, Long> {

}
