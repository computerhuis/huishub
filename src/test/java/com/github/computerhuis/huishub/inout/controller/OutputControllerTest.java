package com.github.computerhuis.huishub.inout.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Map;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.github.computerhuis.huishub.cdm.enumeration.EquipmentStatus;
import com.github.computerhuis.huishub.cdm.model.Equipment;
import com.github.computerhuis.huishub.cdm.model.PersonDetails;
import com.github.computerhuis.huishub.cdm.repository.EquipmentRepository;
import com.github.computerhuis.huishub.cdm.repository.PersonDetailsRepository;

class OutputControllerTest {

    private final EquipmentRepository equipmentRepository = mock(EquipmentRepository.class);
    private final PersonDetailsRepository personDetailsRepository = mock(PersonDetailsRepository.class);
    private final OutputController controller = new OutputController(equipmentRepository, personDetailsRepository);

    @Test
    void uitgevenMarksSelectedEquipmentAsGiftIssuedForSelectedPerson() {
        var person = new PersonDetails(
                7L, null, "Ada", null, "Lovelace", null, null, null, null, null, null,
                null, null, null, null, null, null, false, false);
        var equipment = new Equipment(
                12L, null, EquipmentStatus.SUITABLE_FOR_GIFT, null, null, "SERIAL-12", null, null,
                Map.of(), null, null);
        var redirectAttributes = mock(RedirectAttributes.class);
        when(personDetailsRepository.findById(7L)).thenReturn(Optional.of(person));
        when(equipmentRepository.findById(12L)).thenReturn(Optional.of(equipment));

        assertEquals("redirect:/inuit/uitgave", controller.uitgeven(7L, 12L, redirectAttributes));

        var savedEquipment = org.mockito.ArgumentCaptor.forClass(Equipment.class);
        verify(equipmentRepository).save(savedEquipment.capture());
        assertEquals(EquipmentStatus.GIFT_ISSUED, savedEquipment.getValue().status());
        assertEquals(7L, savedEquipment.getValue().ownerId());
        verify(redirectAttributes).addFlashAttribute(any(String.class), any(Object.class));
    }
}
