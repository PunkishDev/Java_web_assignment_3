package dev.punkish.billmanager.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

// TODO: The dashboard page (GET /). See "Pages and URLs" in the brief.
@Controller 
public class DashboardController {
    @GetMapping("/")
    public String dashboard(Model model) {
        return "dashboard";
    }
}
