package com.github.computerhuis.huishub.cdm.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.ListCrudRepository;

import com.github.computerhuis.huishub.cdm.model.Ticket;

public interface TicketRepository extends ListCrudRepository<Ticket, Long>,
        PagingAndSortingRepository<Ticket, Long> {

    Page<Ticket> findByEquipmentId(long equipmentId, Pageable pageable);
}
