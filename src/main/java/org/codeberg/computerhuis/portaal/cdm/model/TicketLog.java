package org.codeberg.computerhuis.portaal.cdm.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;


@Table(name = "ticket_log")
public record TicketLog(


    Long ticketId,
    @Id
    LocalDateTime date,

    Long volunteerId,
    String log
) {
}
