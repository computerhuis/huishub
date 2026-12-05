package com.github.computerhuis.huishub.cdm.view;

import static org.apache.commons.lang3.StringUtils.isNotBlank;

import java.time.LocalDateTime;

import org.hibernate.annotations.Immutable;

import com.github.computerhuis.huishub.cdm.enumeration.TicketStatusType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.val;

@Setter
@Getter
@Entity
@Immutable
@Table(name = "ticket_status_overview")
@IdClass(TicketStatusOverviewPrimaryKey.class)
public class TicketStatusOverview {

    @Id
    private Long ticketId;
    @Id
    private LocalDateTime date;

    private String subject;

    private Long equipmentId;
    private Long volunteerId;
    private String firstName;
    private String infix;
    private String lastName;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TicketStatusType status;

    public String getFullname() {
        val value = new StringBuilder();
        value.append(firstName);
        if (isNotBlank(infix)) {
            value.append(" ");
            value.append(infix);
        }
        if (isNotBlank(lastName)) {
            value.append(" ");
            value.append(lastName);
        }
        return value.toString();
    }
}
