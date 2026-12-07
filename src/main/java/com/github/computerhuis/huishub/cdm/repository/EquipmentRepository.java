package com.github.computerhuis.huishub.cdm.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.github.computerhuis.huishub.cdm.enumeration.EquipmentStatus;
import com.github.computerhuis.huishub.cdm.model.Equipment;

public interface EquipmentRepository extends ListCrudRepository<Equipment, Long>,
        PagingAndSortingRepository<Equipment, Long> {

    Page<Equipment> findByStatus(EquipmentStatus status, Pageable pageable);

    Page<Equipment> findByDonorId(Long donorId, Pageable pageable);

    boolean existsBySerialNumberAndDonorId(String serialNumber, Long donorId);
}
