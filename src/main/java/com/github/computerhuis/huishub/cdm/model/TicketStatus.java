package com.github.computerhuis.huishub.cdm.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import com.github.computerhuis.huishub.cdm.enumeration.TicketStatusType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@DynamicUpdate
@DynamicInsert
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ticket_status")
@IdClass(TicketStatusPrimaryKey.class)
public class TicketStatus {

    @Id
    private Long ticketId;
    @Id
    private LocalDateTime date;

    private Long volunteerId;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TicketStatusType status;
}
