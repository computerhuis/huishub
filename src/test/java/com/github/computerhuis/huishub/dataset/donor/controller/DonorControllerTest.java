package com.github.computerhuis.huishub.dataset.donor.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.validation.BindingResult;

import com.github.computerhuis.huishub.cdm.model.Donor;
import com.github.computerhuis.huishub.cdm.model.Equipment;
import com.github.computerhuis.huishub.cdm.repository.DonorRepository;
import com.github.computerhuis.huishub.cdm.repository.EquipmentRepository;

class DonorControllerTest {

    private final DonorRepository donorRepository = mock(DonorRepository.class);
    private final EquipmentRepository equipmentRepository = mock(EquipmentRepository.class);
    private final DonorController controller = new DonorController(donorRepository, equipmentRepository);

    @Test
    void listAddsPagedDonorsToModel() {
        var pageable = PageRequest.of(0, 10);
        Page<Donor> expected = new PageImpl<>(List.of());
        when(donorRepository.findAll(pageable)).thenReturn(expected);
        var model = new ExtendedModelMap();

        assertEquals("dataset/donor/list.html", controller.list(pageable, model));
        assertSame(expected, model.getAttribute("donors"));
    }

    @Test
    void equipmentAddsDonorAndItsPagedEquipmentToModel() {
        var donor = donor(12L, LocalDateTime.of(2024, 1, 2, 3, 4));
        var pageable = PageRequest.of(0, 10);
        Page<Equipment> expected = new PageImpl<>(List.of());
        when(donorRepository.findById(12L)).thenReturn(Optional.of(donor));
        when(equipmentRepository.findByDonorId(12L, pageable)).thenReturn(expected);
        var model = new ExtendedModelMap();

        assertEquals("dataset/donor/equipment.html", controller.equipment(12L, pageable, model));
        assertSame(donor, model.getAttribute("donor"));
        assertSame(expected, model.getAttribute("equipment"));
    }

    @Test
    void savePreservesRegistrationDateWhenUpdatingDonor() {
        var registered = LocalDateTime.of(2024, 1, 2, 3, 4);
        var existing = donor(12L, registered);
        var submitted = donor(12L, null);
        when(donorRepository.findById(12L)).thenReturn(Optional.of(existing));
        when(donorRepository.save(any(Donor.class))).thenAnswer(invocation -> invocation.getArgument(0));
        var bindingResult = mock(BindingResult.class);
        when(bindingResult.hasErrors()).thenReturn(false);

        assertEquals("redirect:/dataset/donor/12",
                controller.save(submitted, bindingResult, new ExtendedModelMap()));

        var savedDonor = org.mockito.ArgumentCaptor.forClass(Donor.class);
        verify(donorRepository).save(savedDonor.capture());
        assertEquals(registered, savedDonor.getValue().registered());
    }

    private Donor donor(Long id, LocalDateTime registered) {
        return new Donor(id, "Donor", true, null, null, null, null, null, null, null, null, null, registered, null);
    }
}
