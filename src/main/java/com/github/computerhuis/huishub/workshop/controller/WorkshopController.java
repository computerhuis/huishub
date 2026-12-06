package com.github.computerhuis.huishub.workshop.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.github.computerhuis.huishub.workshop.repository.TickerOverviewRepository;

@Controller
@RequestMapping("/workshop")
record WorkshopController(
        TickerOverviewRepository tickerOverviewRepository) {

    @GetMapping
    public String get(
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) final Pageable pageable,
            final Model model) {
        model.addAttribute("tickets", tickerOverviewRepository.getActiveTickets(pageable));
        return "workshop/list";
    }
}
