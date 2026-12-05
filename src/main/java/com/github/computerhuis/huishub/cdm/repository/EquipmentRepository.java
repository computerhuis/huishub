package com.github.computerhuis.huishub.cdm.repository;

import org.springframework.data.repository.ListCrudRepository;

import com.github.computerhuis.huishub.cdm.model.Equipment;

public interface EquipmentRepository extends ListCrudRepository<Equipment, Long> {
}
