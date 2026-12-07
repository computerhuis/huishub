package com.github.computerhuis.huishub.dataset.person.controller;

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

import com.github.computerhuis.huishub.cdm.repository.PersonRepository;
import com.github.computerhuis.huishub.cdm.repository.TimesheetOverviewRepository;

@Controller
@RequestMapping("/dataset/person/timesheet")
record TimesheetController(
        TimesheetOverviewRepository timesheetOverviewRepository,
        PersonRepository personRepository) {

    @GetMapping
    public String list(
            @PageableDefault(size = 10, sort = "registered", direction = Sort.Direction.DESC) final Pageable pageable,
            final Model model) {
        model.addAttribute("timesheets", timesheetOverviewRepository.findAll(pageable));
        return "dataset/person/timesheet/list.html";
    }

    @GetMapping("/{personId:\\d+}")
    public String personTimesheet(
            @PathVariable final long personId,
            @PageableDefault(size = 15, sort = "registered", direction = Sort.Direction.DESC) final Pageable pageable,
            final Model model) {
        final var person = personRepository.findById(personId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Person not found"));
        model.addAttribute("person", person);
        model.addAttribute("timesheets", timesheetOverviewRepository.findByPersonId(personId, pageable));
        return "dataset/person/timesheet/crud.html";
    }
}
