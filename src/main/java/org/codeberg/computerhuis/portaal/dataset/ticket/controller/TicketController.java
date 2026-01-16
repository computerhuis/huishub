package org.codeberg.computerhuis.portaal.dataset.ticket.controller;

import lombok.val;
import org.codeberg.computerhuis.portaal.cdm.repository.EquipmentRepository;
import org.codeberg.computerhuis.portaal.cdm.repository.TicketLogRepository;
import org.codeberg.computerhuis.portaal.cdm.repository.TicketRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;

@Controller
@RequestMapping("/dataset/ticket")
record TicketController(
    EquipmentRepository equipmentRepository,
    TicketRepository ticketRepository,
    TicketLogRepository ticketLogRepository
) {
    @GetMapping
    public String tickets() {

        return "dataset/ticket/all.html";
    }

    @GetMapping("/{id:\\d+}")
    public String ticket(@PathVariable final long id, final Model model) {

        val ticketOpt = ticketRepository.findById(id);
        if (ticketOpt.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket not found");
        }

        val ticket = ticketOpt.get();
        model.addAttribute("ticket", ticket);
//        model.addAttribute("logs", ticketLogRepository.getTicketLogs(ticket.id()));

        val equipment = equipmentRepository.findById(ticket.equipmentId());
        equipment.ifPresent(value -> model.addAttribute("equipment", value));

        return "dataset/ticket/crud.html";
    }
}
