package com.github.computerhuis.huishub.cdm.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import com.github.computerhuis.huishub.cdm.enumeration.TicketStatusType;
import com.github.computerhuis.huishub.cdm.enumeration.TicketType;

@Table("equipment_history")
public record EquipmentHistory(
        @Id Long ticketId,
        TicketStatusType status,
        Long equipmentId,
        TicketType ticketType,
        LocalDateTime registered,
        String subject,
        String firstName,
        String infix,
        String lastName) implements Person {
}
