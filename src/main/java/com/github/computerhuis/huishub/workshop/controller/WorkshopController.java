package com.github.computerhuis.huishub.workshop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.github.computerhuis.huishub.workshop.repository.TickerOverviewRepository;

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
