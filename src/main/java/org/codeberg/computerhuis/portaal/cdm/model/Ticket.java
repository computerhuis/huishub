package org.codeberg.computerhuis.portaal.cdm.model;

import org.codeberg.computerhuis.portaal.cdm.enumeration.TicketType;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.MappedCollection;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Table(name = "tickets")
public record Ticket(
    @Id
    Long id,
    TicketType ticketType,
    Long equipmentId,
    String subject,
    String description,

    Map<String, String> details,

    LocalDateTime registered,
    LocalDateTime unregistered,

    @MappedCollection(idColumn = "ticket_id", keyColumn = "ticket_id")
    List<TicketLogOverview> logs
) {
}
