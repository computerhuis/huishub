package com.github.computerhuis.huishub.dataset.equipment.controller;

import java.util.Map;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import com.github.computerhuis.huishub.cdm.enumeration.EquipmentCategoryType;
import com.github.computerhuis.huishub.cdm.enumeration.EquipmentStatus;
import com.github.computerhuis.huishub.cdm.model.Equipment;
import com.github.computerhuis.huishub.cdm.repository.EquipmentRepository;
import com.github.computerhuis.huishub.cdm.repository.TicketRepository;

import lombok.val;

@Controller
@RequestMapping("/dataset/equipment")
public class EquipmentController {

    private final EquipmentRepository equipmentRepository;
    private final TicketRepository ticketRepository;

    public EquipmentController(
            EquipmentRepository equipmentRepository,
            TicketRepository ticketRepository) {
        this.equipmentRepository = equipmentRepository;
        this.ticketRepository = ticketRepository;
    }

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
        addEquipmentOptions(model);
        return "dataset/equipment/crud.html";
    }

    @GetMapping("/{id:\\d+}")
    public String get(@PathVariable final long id, final Model model) {
        val equipmentOpt = equipmentRepository.findById(id);
        if (equipmentOpt.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipment not found");
        }

        model.addAttribute("equipment", equipmentOpt.get());
        addEquipmentOptions(model);
        return "dataset/equipment/crud.html";
    }

    @GetMapping("/history/{id:\\d+}")
    public String history(
            @PathVariable final long id,
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) final Pageable pageable,
            final Model model) {
        val equipmentOpt = equipmentRepository.findById(id);
        if (equipmentOpt.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipment not found");
        }

        model.addAttribute("equipment", equipmentOpt.get());
        model.addAttribute("history", ticketRepository.findByEquipmentId(id, pageable));
        return "dataset/equipment/history.html";
    }

    @GetMapping("/stock")
    public String stock(
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) final Pageable pageable,
            final Model model) {
        model.addAttribute("list", equipmentRepository.findAll(pageable));
        return "dataset/equipment/stock.html";
    }

    private void addEquipmentOptions(final Model model) {
        model.addAttribute("equipmentCategories", EquipmentCategoryType.values());
        model.addAttribute("equipmentStatuses", EquipmentStatus.values());
    }
}
