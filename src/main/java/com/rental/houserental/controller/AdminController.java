package com.rental.houserental.controller;

import com.rental.houserental.entity.House;
import com.rental.houserental.service.HouseService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.util.Optional;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private HouseService houseService;

    // Helper to check admin session
    private boolean isAdmin(HttpSession session) {
        return "ADMIN".equals(session.getAttribute("userRole"));
    }

    @GetMapping
    public String dashboard(HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        model.addAttribute("houses", houseService.getAllHouses());
        return "admin/dashboard";
    }

    @GetMapping("/add")
    public String showAddForm(HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        model.addAttribute("house", new House());
        return "admin/form";
    }

    @PostMapping("/add")
    public String addHouse(@ModelAttribute House house,
                           @RequestParam("imageFile") MultipartFile imageFile,
                           @RequestParam(value = "extraImageFiles", required = false) MultipartFile[] extraImageFiles,
                           HttpSession session,
                           RedirectAttributes redirectAttributes) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        try {
            houseService.saveHouse(house, imageFile, extraImageFiles);
            redirectAttributes.addFlashAttribute("successMessage", "House added successfully!");
        } catch (IOException e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error saving image: " + e.getMessage());
        }
        return "redirect:/admin";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        Optional<House> house = houseService.getHouseById(id);
        if (house.isPresent()) {
            model.addAttribute("house", house.get());
            return "admin/form";
        }
        return "redirect:/admin";
    }

    @PostMapping("/edit/{id}")
    public String updateHouse(@PathVariable Long id,
                              @ModelAttribute House house,
                              @RequestParam("imageFile") MultipartFile imageFile,
                              @RequestParam(value = "extraImageFiles", required = false) MultipartFile[] extraImageFiles,
                              HttpSession session,
                              RedirectAttributes redirectAttributes) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        try {
            house.setId(id);
            houseService.updateHouse(house, imageFile, extraImageFiles);
            redirectAttributes.addFlashAttribute("successMessage", "House updated successfully!");
        } catch (IOException e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error updating image: " + e.getMessage());
        }
        return "redirect:/admin";
    }

    @GetMapping("/delete/{id}")
    public String deleteHouse(@PathVariable Long id, HttpSession session, RedirectAttributes redirectAttributes) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        houseService.deleteHouse(id);
        redirectAttributes.addFlashAttribute("successMessage", "House deleted successfully!");
        return "redirect:/admin";
    }
}
