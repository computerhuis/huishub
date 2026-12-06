package com.github.computerhuis.huishub.dataset.ticket.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;

import com.github.computerhuis.huishub.cdm.repository.EquipmentRepository;
import com.github.computerhuis.huishub.cdm.repository.TicketLogRepository;
import com.github.computerhuis.huishub.cdm.repository.TicketRepository;

import lombok.val;

@Controller
@RequestMapping("/dataset/ticket")
record TicketController(
        EquipmentRepository equipmentRepository,
        TicketRepository ticketRepository,
        TicketLogRepository y) {

    @GetMapping
        public String tickets(
                @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) final Pageable pageable,
                final Model model) {
            model.addAttribute("tickets", ticketRepository.findAll(pageable));
        return "dataset/ticket/list.html";
    }

    @GetMapping("/{id:\\d+}")
    public String ticket(@PathVariable final long id, final Model model) {

        val ticketOpt = ticketRepository.findById(id);
        if (ticketOpt.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket not found");
        }

        val ticket = ticketOpt.get();
        model.addAttribute("ticket", ticket);

        val equipment = equipmentRepository.findById(ticket.equipmentId());
        equipment.ifPresent(value -> model.addAttribute("equipment", value));

        return "dataset/ticket/crud.html";
    }
}
