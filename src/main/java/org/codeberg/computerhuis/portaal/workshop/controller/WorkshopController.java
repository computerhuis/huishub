package org.codeberg.computerhuis.portaal.workshop.controller;

import org.codeberg.computerhuis.portaal.workshop.repository.TickerOverviewRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/workshop")
record WorkshopController(
    TickerOverviewRepository tickerOverviewRepository
) {

    @GetMapping
    public String get(final Model model) {
        model.addAttribute("tickets", tickerOverviewRepository.getActiveTickets());
        return "workshop/list";
    }
}
