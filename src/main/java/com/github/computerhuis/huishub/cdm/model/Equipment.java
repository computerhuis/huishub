package com.github.computerhuis.huishub.cdm.model;


import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import com.github.computerhuis.huishub.cdm.enumeration.EquipmentCategoryType;
import com.github.computerhuis.huishub.cdm.enumeration.EquipmentStatus;

import java.time.LocalDateTime;
import java.util.Map;

@Table(name = "equipment")
public record Equipment(

    @Id
    Long id,
    EquipmentCategoryType category,
    EquipmentStatus status,
    Long ownerId,
    Long donorId,
    String serialNumber,
    String manufacturer,
    String model,

    Map<String, String> specification,

    LocalDateTime registered,
    LocalDateTime unregistered
) {
}
