package com.github.computerhuis.huishub.cdm.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.github.computerhuis.huishub.cdm.model.EquipmentHistory;

public interface EquipmentHistoryRepository extends ListCrudRepository<EquipmentHistory, Long>,
        PagingAndSortingRepository<EquipmentHistory, Long> {

    Page<EquipmentHistory> findByEquipmentIdOrderByTicketIdDesc(Long equipmentId, Pageable pageable);
}
