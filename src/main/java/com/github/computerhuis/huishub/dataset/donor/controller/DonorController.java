package com.github.computerhuis.huishub.dataset.donor.controller;

import java.time.LocalDateTime;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.github.computerhuis.huishub.cdm.model.Donor;
import com.github.computerhuis.huishub.cdm.repository.DonorRepository;
import com.github.computerhuis.huishub.cdm.repository.EquipmentRepository;

import jakarta.validation.Valid;
import lombok.val;

@Controller
@RequestMapping("/dataset/donor")
record DonorController(
        DonorRepository donorRepository,
        EquipmentRepository equipmentRepository) {

    @GetMapping
    public String list(
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) final Pageable pageable,
            final Model model) {
        model.addAttribute("donors", donorRepository.findAll(pageable));
        return "dataset/donor/list.html";
    }

    @GetMapping("/crud")
    public String create(final Model model) {
        model.addAttribute("donor", emptyDonor());
        model.addAttribute("registered", null);
        return "dataset/donor/crud.html";
    }

    @GetMapping("/{id:\\d+}")
    public String get(@PathVariable final long id, final Model model) {
        val donor = findDonor(id);
        model.addAttribute("donor", donor);
        model.addAttribute("registered", donor.registered());
        return "dataset/donor/crud.html";
    }

    @GetMapping("/equipment/{id:\\d+}")
    public String equipment(
            @PathVariable final long id,
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) final Pageable pageable,
            final Model model) {
        model.addAttribute("donor", findDonor(id));
        model.addAttribute("equipment", equipmentRepository.findByDonorId(id, pageable));
        return "dataset/donor/equipment.html";
    }

    @PostMapping("/save")
    public String save(
            @Valid @ModelAttribute("donor") final Donor donor,
            final BindingResult bindingResult,
            final Model model) {
        final LocalDateTime registered;
        if (donor.id() == null) {
            registered = LocalDateTime.now();
        } else {
            registered = findDonor(donor.id()).registered();
        }

        model.addAttribute("registered", registered);
        if (bindingResult.hasErrors()) {
            return "dataset/donor/crud.html";
        }

        val donorToSave = new Donor(
                donor.id(),
                donor.name(),
                donor.reporting(),
                donor.email(),
                donor.mobile(),
                donor.telephone(),
                donor.postalCode(),
                donor.street(),
                donor.houseNumber(),
                donor.houseNumberAddition(),
                donor.city(),
                donor.comments(),
                registered,
                donor.unregistered());
        val savedDonor = donorRepository.save(donorToSave);
        return "redirect:/dataset/donor/" + savedDonor.id();
    }

    private Donor findDonor(final long id) {
        return donorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Donor not found"));
    }

    private Donor emptyDonor() {
        return new Donor(null, "", false, null, null, null, null, null, null, null, null, null, null, null);
    }
}
