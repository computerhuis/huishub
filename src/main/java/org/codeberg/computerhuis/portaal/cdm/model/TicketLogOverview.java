package org.codeberg.computerhuis.portaal.cdm.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("ticket_log_overview")
public record TicketLogOverview(
    @Id
    LocalDateTime date,
    String log,
    Long volunteerId,
    String firstName,
    String infix,
    String lastName) implements Person {
}
