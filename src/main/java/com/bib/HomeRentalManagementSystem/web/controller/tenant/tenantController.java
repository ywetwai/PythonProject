package com.bib.HomeRentalManagementSystem.web.controller.tenant;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/tenant")
public class tenantController {
    @GetMapping("/dashboard")
    public ModelAndView tenantDashboard() {
        ModelAndView mv = new ModelAndView("tenant/tenantDashboard");
        mv.addObject("page", "dashboard");
        mv.addObject("pageTitle", "Dashboard");
        return mv;
    }

    @GetMapping("/myRentals")
    public ModelAndView myRentals() {
        ModelAndView mv = new ModelAndView("tenant/myRentals");
        mv.addObject("page", "myRentals");
        mv.addObject("pageTitle", "My Rentals");
        return mv;
    }

    @GetMapping("/payments")
    public ModelAndView payments() {
        ModelAndView mv = new ModelAndView("tenant/payments");
        mv.addObject("page", "payments");
        mv.addObject("pageTitle", "Payments");
        return mv;
    }

    @GetMapping("/maintenance")
    public ModelAndView maintenance() {
        ModelAndView mv = new ModelAndView("tenant/maintenance");
        mv.addObject("page", "maintenance");
        mv.addObject("pageTitle", "Maintenance");
        return mv;
    }

    @GetMapping("/documents")
    public ModelAndView documents() {
        ModelAndView mv = new ModelAndView("tenant/documents");
        mv.addObject("page", "documents");
        mv.addObject("pageTitle", "Documents");
        return mv;
    }

    @GetMapping("/reports")
    public ModelAndView reports() {
        ModelAndView mv = new ModelAndView("tenant/reports");
        mv.addObject("page", "reports");
        mv.addObject("pageTitle", "Reports");
        return mv;
    }

    @GetMapping("/profile")
    public ModelAndView profile() {
        ModelAndView mv = new ModelAndView("tenant/profile");
        mv.addObject("page", "profile");
        mv.addObject("pageTitle", "Profile");
        return mv;
    }
}