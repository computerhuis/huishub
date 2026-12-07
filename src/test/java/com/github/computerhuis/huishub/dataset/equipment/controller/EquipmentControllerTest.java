package com.github.computerhuis.huishub.dataset.equipment.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.ui.ExtendedModelMap;

import com.github.computerhuis.huishub.cdm.enumeration.EquipmentStatus;
import com.github.computerhuis.huishub.cdm.model.Equipment;
import com.github.computerhuis.huishub.cdm.repository.DonorRepository;
import com.github.computerhuis.huishub.cdm.repository.EquipmentHistoryRepository;
import com.github.computerhuis.huishub.cdm.repository.EquipmentRepository;
import com.github.computerhuis.huishub.cdm.repository.PersonRepository;

class EquipmentControllerTest {

    private final EquipmentRepository equipmentRepository = mock(EquipmentRepository.class);
    private final EquipmentController controller = new EquipmentController(
            equipmentRepository,
            mock(DonorRepository.class),
            mock(PersonRepository.class),
            mock(EquipmentHistoryRepository.class));

    @Test
    void stockOnlyListsEquipmentSuitableForGift() {
        var pageable = PageRequest.of(0, 10);
        Page<Equipment> expected = new PageImpl<>(List.of());
        when(equipmentRepository.findByStatus(EquipmentStatus.SUITABLE_FOR_GIFT, pageable)).thenReturn(expected);
        var model = new ExtendedModelMap();

        assertEquals("dataset/equipment/stock.html", controller.stock(pageable, model));
        assertSame(expected, model.getAttribute("list"));
        verify(equipmentRepository).findByStatus(EquipmentStatus.SUITABLE_FOR_GIFT, pageable);
    }

    @Test
    void addingSpecificationPreservesExistingEquipmentRegistration() {
        var registered = LocalDateTime.of(2024, 1, 2, 3, 4);
        var existing = new Equipment(
                7L, null, null, null, null, null, null, null, Map.of("CPU", "old"), registered, null);
        var submitted = new Equipment(
                7L, null, null, null, null, null, null, null, Map.of("CPU", "new"), null, null);
        when(equipmentRepository.findById(7L)).thenReturn(Optional.of(existing));
        when(equipmentRepository.save(any(Equipment.class))).thenAnswer(invocation -> invocation.getArgument(0));

        assertEquals("redirect:/dataset/equipment/7", controller.save(submitted, "true", null));

        var saved = org.mockito.ArgumentCaptor.forClass(Equipment.class);
        verify(equipmentRepository).save(saved.capture());
        assertEquals(registered, saved.getValue().registered());
        assertEquals(Map.of("CPU", "new", "nieuw-1", ""), saved.getValue().specification());
    }
}
