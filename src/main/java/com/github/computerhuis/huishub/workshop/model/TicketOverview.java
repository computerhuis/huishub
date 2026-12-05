package com.github.computerhuis.huishub.workshop.model;


import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.MappedCollection;
import org.springframework.data.relational.core.mapping.Table;

import com.github.computerhuis.huishub.cdm.enumeration.EquipmentCategoryType;
import com.github.computerhuis.huishub.cdm.enumeration.TicketStatusType;
import com.github.computerhuis.huishub.cdm.enumeration.TicketType;
import com.github.computerhuis.huishub.cdm.model.Person;
import com.github.computerhuis.huishub.cdm.model.TicketLogOverview;

import java.time.LocalDateTime;
import java.util.List;

@Table("ticket_overview")
public record TicketOverview(
    @Id
    Long id,
    TicketStatusType status,
    Long equipmentId,
    TicketType ticketType,
    LocalDateTime registered,
    LocalDateTime unregistered,
    String subject,
    String description,
    String firstName,
    String infix,
    String lastName,
    EquipmentCategoryType category,
    String manufacturer,
    String model,
    @MappedCollection(idColumn = "ticket_id", keyColumn = "ticket_id")
    List<TicketLogOverview> logs
) implements Person {
}
