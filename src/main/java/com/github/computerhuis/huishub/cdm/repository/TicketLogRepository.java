package com.github.computerhuis.huishub.cdm.repository;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.query.Param;

import com.github.computerhuis.huishub.cdm.model.TicketLog;

import java.util.List;

public interface TicketLogRepository extends ListCrudRepository<TicketLog, Long> {

    @Query("SELECT t.* FROM ticket_log t WHERE ticket_id = :ticketId")
    List<TicketLog> getTicketLogs(@Param("ticketId") long ticketId);
}
