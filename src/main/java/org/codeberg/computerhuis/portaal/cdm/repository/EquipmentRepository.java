package org.codeberg.computerhuis.portaal.cdm.repository;

import org.codeberg.computerhuis.portaal.cdm.model.Equipment;
import org.springframework.data.repository.ListCrudRepository;

public interface EquipmentRepository extends ListCrudRepository<Equipment, Long> {
}
