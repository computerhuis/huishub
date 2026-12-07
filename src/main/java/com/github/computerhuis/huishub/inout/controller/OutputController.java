package com.github.computerhuis.huishub.inout.controller;

import java.time.LocalDateTime;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.github.computerhuis.huishub.cdm.enumeration.EquipmentStatus;
import com.github.computerhuis.huishub.cdm.model.Equipment;
import com.github.computerhuis.huishub.cdm.model.PersonDetails;
import com.github.computerhuis.huishub.cdm.repository.EquipmentRepository;
import com.github.computerhuis.huishub.cdm.repository.PersonDetailsRepository;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/inuit")
@RequiredArgsConstructor
public class OutputController {

    private final EquipmentRepository equipmentRepository;
    private final PersonDetailsRepository personDetailsRepository;

    @GetMapping("/uitgave")
    public String uitgave(
            @RequestParam(required = false) final String voornaam,
            @RequestParam(required = false) final String achternaam,
            @RequestParam(required = false) final Long personId,
            @RequestParam(required = false) final Long equipmentId,
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) final Pageable pageable,
            final Model model) {
        model.addAttribute("voornaam", voornaam);
        model.addAttribute("achternaam", achternaam);
        model.addAttribute("selectedPersonId", personId);
        model.addAttribute("selectedEquipmentId", equipmentId);
        model.addAttribute("stock", equipmentRepository.findByStatus(EquipmentStatus.SUITABLE_FOR_GIFT, pageable));

        if (personId != null) {
            model.addAttribute("selectedPerson", findPerson(personId));
        }
        if (equipmentId != null) {
            model.addAttribute("selectedEquipment", findEquipment(equipmentId));
        }
        if ((voornaam != null && !voornaam.isBlank()) || (achternaam != null && !achternaam.isBlank())) {
            model.addAttribute("results", personDetailsRepository.search(voornaam, achternaam, pageable));
        }
        return "inuit/uitgave.html";
    }

    @PostMapping("/uitgave")
    @Transactional
    public String uitgeven(
            @RequestParam(required = false) final Long personId,
            @RequestParam(required = false) final Long equipmentId,
            final RedirectAttributes redirectAttributes) {
        if (personId == null || equipmentId == null) {
            redirectAttributes.addFlashAttribute("warning", "Kies eerst een klant en een apparaat.");
            return "redirect:/inuit/uitgave";
        }

        final PersonDetails person = findPerson(personId);
        final Equipment equipment = findEquipment(equipmentId);
        if (equipment.status() != EquipmentStatus.SUITABLE_FOR_GIFT) {
            redirectAttributes.addFlashAttribute("warning", "Dit apparaat is niet meer beschikbaar voor uitgave.");
            return "redirect:/inuit/uitgave";
        }

        equipmentRepository.save(new Equipment(
                equipment.id(),
                equipment.category(),
                EquipmentStatus.GIFT_ISSUED,
                person.id(),
                equipment.donorId(),
                equipment.serialNumber(),
                equipment.manufacturer(),
                equipment.model(),
                equipment.specification(),
                equipment.registered(),
                equipment.unregistered() == null ? LocalDateTime.now() : equipment.unregistered()));

        redirectAttributes.addFlashAttribute(
                "success",
                "Apparaat %d is uitgegeven aan %s.".formatted(equipment.id(), person.fullname()));
        return "redirect:/inuit/uitgave";
    }

    private PersonDetails findPerson(final long id) {
        return personDetailsRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Person not found"));
    }

    private Equipment findEquipment(final long id) {
        return equipmentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipment not found"));
    }
}
