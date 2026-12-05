package com.github.computerhuis.huishub.setting.postal.controller;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.github.computerhuis.huishub.setting.postal.repository.PostalRepository;

@RequestMapping("/settings/postal")
@Controller
record PostalController(
    PostalRepository postalRepository
) {

    @GetMapping
    public String list(
        @RequestParam(defaultValue = "0") final int page,
        @RequestParam(defaultValue = "10") final int size,
        @RequestParam(defaultValue = "code") String sortBy,
        final Model model) {

        model.addAttribute("size", size);
        model.addAttribute("sortBy", sortBy);

        model.addAttribute("postals", postalRepository.findAll(
            PageRequest.of(page, size, Sort.by(sortBy))
        ));


        return "settings/postal/list";
    }

    @GetMapping("{code}")
    public String view(@PathVariable final String code,
                       final Model model) {
        model.addAttribute("postal", postalRepository.findByCode(code));
        return "settings/postal/crud";
    }
}
