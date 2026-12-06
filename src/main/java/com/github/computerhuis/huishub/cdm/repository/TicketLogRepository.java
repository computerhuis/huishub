package com.github.computerhuis.huishub.cdm.repository;

import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.github.computerhuis.huishub.cdm.model.TicketLog;

public interface TicketLogRepository extends CrudRepository<TicketLog, LocalDateTime>,
        PagingAndSortingRepository<TicketLog, LocalDateTime> {

    Page<TicketLog> findByTicketId(long ticketId, Pageable pageable);
}
