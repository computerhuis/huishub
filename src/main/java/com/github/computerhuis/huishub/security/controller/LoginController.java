package com.github.computerhuis.huishub.security.controller;

import lombok.val;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.github.computerhuis.huishub.cdm.enumeration.SecurityRoleType;
import com.github.computerhuis.huishub.security.repository.UserRepository;

@Controller
@RequestMapping("/login")
record LoginController(
    UserRepository loginRepository
) {

    @GetMapping
    String login(final Model model) {
        val volunteers = loginRepository.findBUsers(SecurityRoleType.ROLE_VOLUNTEER);
        model.addAttribute("volunteers", volunteers);
        return "login";
    }
}
