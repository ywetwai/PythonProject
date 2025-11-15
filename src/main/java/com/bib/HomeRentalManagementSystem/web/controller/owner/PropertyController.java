package com.bib.HomeRentalManagementSystem.web.controller.owner;

import com.bib.HomeRentalManagementSystem.system.bl.service.property.PropertyService;
import com.bib.HomeRentalManagementSystem.system.persistence.entity.Property;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/owner/property")
public class PropertyController {

    private final PropertyService propertyService;

    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    // Show add/edit form
    @GetMapping("/form")
    public String showForm(@RequestParam(value = "id", required = false) Long id, Model model) {
        Property property = (id != null) ? propertyService.getPropertyById(id) : new Property();
        model.addAttribute("property", property);
        return "owner/property_form";
    }

    @PostMapping("/save")
    public String saveProperty(@ModelAttribute Property property,
                               @RequestParam("imageFiles") List<MultipartFile> imageFiles) throws IOException {
        propertyService.saveProperty(property, imageFiles);
        return "redirect:/owner/ownerdashboard";
    }


    // List all properties
    @GetMapping("/list")
    public String listProperties(Model model) {
        model.addAttribute("properties", propertyService.getAllProperties());
        return "owner/property_list";
    }

    // Delete a property
    @GetMapping("/delete/{id}")
    public String deleteProperty(@PathVariable Long id) {
        propertyService.deleteProperty(id);
        return "redirect:/owner/property/list";
    }
    @GetMapping("/property/{id}")
    public String showPropertyDetail(@PathVariable Long id) {

        return "property/property_detail";
    }
}
