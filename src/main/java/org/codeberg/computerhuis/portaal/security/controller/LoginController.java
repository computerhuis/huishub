package org.codeberg.computerhuis.portaal.security.controller;

import lombok.val;
import org.codeberg.computerhuis.portaal.cdm.enumeration.SecurityRoleType;
import org.codeberg.computerhuis.portaal.security.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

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
