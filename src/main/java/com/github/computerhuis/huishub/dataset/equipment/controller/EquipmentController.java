package com.github.computerhuis.huishub.dataset.equipment.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import com.github.computerhuis.huishub.cdm.enumeration.EquipmentCategoryType;
import com.github.computerhuis.huishub.cdm.enumeration.EquipmentStatus;
import com.github.computerhuis.huishub.cdm.model.Equipment;
import com.github.computerhuis.huishub.cdm.model.PersonName;
import com.github.computerhuis.huishub.cdm.repository.DonorRepository;
import com.github.computerhuis.huishub.cdm.repository.EquipmentHistoryRepository;
import com.github.computerhuis.huishub.cdm.repository.EquipmentRepository;
import com.github.computerhuis.huishub.cdm.repository.PersonRepository;

import lombok.val;

@Controller
@RequestMapping("/dataset/equipment")
record EquipmentController(
        EquipmentRepository equipmentRepository,
        DonorRepository donorRepository,
        PersonRepository personRepository,
        EquipmentHistoryRepository equipmentHistoryRepository) {

    @GetMapping
    public String list(
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) final Pageable pageable,
            @RequestParam(required = false) final EquipmentStatus selectedStatus,
            final Model model) {
        model.addAttribute("list", selectedStatus == null
                ? equipmentRepository.findAll(pageable)
                : equipmentRepository.findByStatus(selectedStatus, pageable));
        model.addAttribute("equipmentStatuses", EquipmentStatus.values());
        model.addAttribute("selectedStatus", selectedStatus);
        return "dataset/equipment/list.html";
    }

    @GetMapping("/crud")
    public String create(final Model model) {
        model.addAttribute("equipment", new Equipment(
                null, null, null, null, null, null, null, null, Map.of(), null, null));
        addCrudOptions(model, null);
        return "dataset/equipment/crud.html";
    }

    @GetMapping("/{id:\\d+}")
    public String get(@PathVariable final long id, final Model model) {
        val equipmentOpt = equipmentRepository.findById(id);
        if (equipmentOpt.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipment not found");
        }

        model.addAttribute("equipment", equipmentOpt.get());
        addCrudOptions(model, equipmentOpt.get().ownerId());
        return "dataset/equipment/crud.html";
    }

    @PostMapping("/save")
    public String save(
            @ModelAttribute("equipment") final Equipment equipment,
            @RequestParam(required = false) final String addSpecification,
            @RequestParam(required = false) final String deleteSpecification) {
        final LocalDateTime registered;
        if (equipment.id() == null) {
            registered = LocalDateTime.now();
        } else {
            val existing = findEquipment(equipment.id());
            registered = existing.registered();
        }

        val specifications = equipment.specification() == null
                ? new HashMap<String, String>()
                : new HashMap<>(equipment.specification());

        if (addSpecification != null) {
            var suffix = specifications.size();
            var key = "nieuw-%s".formatted(suffix);
            while (specifications.containsKey(key)) {
                key = "nieuw-%s".formatted(++suffix);
            }
            specifications.put(key, "");
        }
        if (deleteSpecification != null) {
            if (!specifications.containsKey(deleteSpecification)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Specification not found");
            }
            specifications.remove(deleteSpecification);
        }

        val equipmentToSave = new Equipment(
                equipment.id(),
                equipment.category(),
                equipment.status(),
                equipment.ownerId(),
                equipment.donorId(),
                equipment.serialNumber(),
                equipment.manufacturer(),
                equipment.model(),
                specifications,
                registered,
                equipment.unregistered());
        val savedEquipment = equipmentRepository.save(equipmentToSave);
        return "redirect:/dataset/equipment/" + savedEquipment.id();
    }

    @GetMapping("/history/{id:\\d+}")
    public String history(
            @PathVariable final long id,
            @PageableDefault(size = 10, sort = "ticketId", direction = Sort.Direction.DESC) final Pageable pageable,
            final Model model) {
        model.addAttribute("equipment", findEquipment(id));
        model.addAttribute("history", equipmentHistoryRepository.findByEquipmentIdOrderByTicketIdDesc(id, pageable));
        return "dataset/equipment/history.html";
    }

    @GetMapping("/stock")
    public String stock(
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) final Pageable pageable,
            final Model model) {
        model.addAttribute("list", equipmentRepository.findByStatus(EquipmentStatus.SUITABLE_FOR_GIFT, pageable));
        return "dataset/equipment/stock.html";
    }

    private Equipment findEquipment(final long id) {
        return equipmentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipment not found"));
    }

    private void addCrudOptions(final Model model, final Long ownerId) {
        model.addAttribute("equipmentCategories", EquipmentCategoryType.values());
        model.addAttribute("equipmentStatuses", EquipmentStatus.values());
        model.addAttribute("donors", donorRepository.findAll());
        final PersonName owner = ownerId == null ? null : personRepository.findById(ownerId).orElse(null);
        model.addAttribute("owner", owner);
    }
}
