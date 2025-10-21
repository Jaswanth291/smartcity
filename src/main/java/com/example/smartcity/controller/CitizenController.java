package com.example.smartcity.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.smartcity.model.Citizen;
import com.example.smartcity.repository.CitizenRepository;

@Controller
public class CitizenController {

    @Autowired
    private CitizenRepository citizenRepository;

    // Dashboard (Home)
    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("citizenCount", citizenRepository.count());
        return "dashboard";
    }

    // Show all citizens
    @GetMapping("/citizens")
    public String listCitizens(Model model) {
        model.addAttribute("citizens", citizenRepository.findAll());
        return "citizens";
    }

    // Show register form
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("citizen", new Citizen());
        return "register";
    }

    // Save new citizen
    @PostMapping("/register")
    public String saveCitizen(@ModelAttribute("citizen") Citizen citizen) {
        citizenRepository.save(citizen);
        return "redirect:/citizens";
    }

    // Edit citizen
    @GetMapping("/citizens/edit/{id}")
    public String editCitizen(@PathVariable Long id, Model model) {
        Citizen citizen = citizenRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid citizen ID:" + id));
        model.addAttribute("citizen", citizen);
        return "edit-citizen";
    }

    // Update citizen
    @PostMapping("/citizens/update/{id}")
    public String updateCitizen(@PathVariable Long id, @ModelAttribute("citizen") Citizen updatedCitizen) {
        Citizen existingCitizen = citizenRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid citizen ID:" + id));
        existingCitizen.setName(updatedCitizen.getName());
        existingCitizen.setEmail(updatedCitizen.getEmail());
        existingCitizen.setPhone(updatedCitizen.getPhone());
        existingCitizen.setCity(updatedCitizen.getCity());
        citizenRepository.save(existingCitizen);
        return "redirect:/citizens";
    }

    // Delete citizen
    @GetMapping("/citizens/delete/{id}")
    public String deleteCitizen(@PathVariable Long id) {
        citizenRepository.deleteById(id);
        return "redirect:/citizens";
    }
}
