package com.github.computerhuis.huishub.dataset.person.controller;

import java.time.LocalDateTime;

import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import com.github.computerhuis.huishub.cdm.model.PersonDetails;
import com.github.computerhuis.huishub.cdm.repository.PersonDetailsRepository;

@Controller
@RequestMapping("/dataset/person")
record PersonController(PersonDetailsRepository personDetailsRepository) {

    @GetMapping
    public String list(
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) final Pageable pageable,
            final Model model) {
        model.addAttribute("persons", personDetailsRepository.findAll(pageable));
        return "dataset/person/list.html";
    }

    @GetMapping("/crud")
    public String createOrEdit(@RequestParam(required = false) final Long id, final Model model) {
        final PersonDetails person = id == null ? PersonDetails.empty() : findPerson(id);
        model.addAttribute("person", person);
        model.addAttribute("registered", person.registered());
        return "dataset/person/crud.html";
    }

    @GetMapping("/{id:\\d+}")
    public String get(@PathVariable final long id, final Model model) {
        final PersonDetails person = findPerson(id);
        model.addAttribute("person", person);
        model.addAttribute("registered", person.registered());
        return "dataset/person/crud.html";
    }

    @PostMapping("/save")
    public String save(
            @Valid @ModelAttribute("person") final PersonDetails person,
            final BindingResult bindingResult,
            final Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("registered", person.id() == null ? null : findPerson(person.id()).registered());
            return "dataset/person/crud.html";
        }

        final LocalDateTime registered = person.id() == null
                ? LocalDateTime.now()
                : findPerson(person.id()).registered();
        final PersonDetails savedPerson = personDetailsRepository.save(person, registered);
        return "redirect:/dataset/person/" + savedPerson.id();
    }

    private PersonDetails findPerson(final long id) {
        return personDetailsRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Person not found"));
    }
}
