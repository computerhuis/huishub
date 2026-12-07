package com.github.computerhuis.huishub.inout.helper;

import java.util.Map;

import org.springframework.stereotype.Component;

import com.github.computerhuis.huishub.cdm.enumeration.EquipmentCategoryType;
import com.github.computerhuis.huishub.cdm.enumeration.EquipmentStatus;
import com.github.computerhuis.huishub.cdm.model.Equipment;
import com.github.computerhuis.huishub.cdm.repository.EquipmentRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Component
public class WriterDigidromenLeergeld {

    private static final long STICHTING_LEERGELD_ID = 61;

    private final EquipmentRepository equipmentRepository;

    public boolean notExist(final String serialNumber) {
        return !equipmentRepository.existsBySerialNumberAndDonorId(serialNumber, STICHTING_LEERGELD_ID);
    }

    public void write(final String serialNumber) {
        equipmentRepository.save(new Equipment(
                null,
                EquipmentCategoryType.LAPTOP,
                EquipmentStatus.INCOMING_GIFT,
                null,
                STICHTING_LEERGELD_ID,
                serialNumber,
                null,
                null,
                Map.of(),
                null,
                null));
    }
}
