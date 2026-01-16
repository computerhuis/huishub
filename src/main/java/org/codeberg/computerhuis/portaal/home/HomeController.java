package org.codeberg.computerhuis.portaal.home;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
record HomeController() {

    @GetMapping
    public String get() {
        return "home";
    }
}
