package com.github.computerhuis.huishub.cdm.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;


@Table(name = "ticket_log")
public record TicketLog(

    Long ticketId,
    @Id
    LocalDateTime date,

    Long volunteerId,
    String log
) {
}
