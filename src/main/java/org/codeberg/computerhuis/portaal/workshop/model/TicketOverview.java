package org.codeberg.computerhuis.portaal.workshop.model;

import org.codeberg.computerhuis.portaal.cdm.enumeration.EquipmentCategoryType;
import org.codeberg.computerhuis.portaal.cdm.enumeration.TicketStatusType;
import org.codeberg.computerhuis.portaal.cdm.enumeration.TicketType;
import org.codeberg.computerhuis.portaal.cdm.model.Person;
import org.codeberg.computerhuis.portaal.cdm.model.TicketLogOverview;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.MappedCollection;
import org.springframework.data.relational.core.mapping.Table;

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
