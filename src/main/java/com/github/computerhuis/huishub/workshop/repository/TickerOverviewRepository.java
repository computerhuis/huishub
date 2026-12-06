package com.github.computerhuis.huishub.workshop.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.github.computerhuis.huishub.cdm.enumeration.TicketStatusType;
import com.github.computerhuis.huishub.workshop.model.TicketOverview;

public interface TickerOverviewRepository extends
        CrudRepository<TicketOverview, Long>,
        PagingAndSortingRepository<TicketOverview, Long> {

    Page<TicketOverview> findByStatusNotOrderByIdDesc(TicketStatusType status, Pageable pageable);

    default Page<TicketOverview> getActiveTickets(Pageable pageable) {
        return findByStatusNotOrderByIdDesc(TicketStatusType.CLOSED, pageable);
    }

}
