package com.bib.HomeRentalManagementSystem.web.controller.owner;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/owner")
public class OwnerController {

    @GetMapping("/ownerdashboard")
    public String showDashboard(Model model) {
        // Add attributes if needed
        return "owner/ownerdashboard"; // Thymeleaf template name
    }
}
