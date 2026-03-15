package com.rental.houserental.controller;

import com.rental.houserental.entity.House;
import com.rental.houserental.service.HouseService;
import com.rental.houserental.service.FavoriteService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Controller
public class HomeController {

    @Autowired
    private HouseService houseService;
    
    @Autowired
    private FavoriteService favoriteService;

    @GetMapping("/")
    public String home(
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "location", required = false) String location,
            @RequestParam(value = "minPrice", required = false) BigDecimal minPrice,
            @RequestParam(value = "maxPrice", required = false) BigDecimal maxPrice,
            @RequestParam(value = "bedrooms", required = false) Integer bedrooms,
            HttpSession session,
            Model model) {

        // Check if user is logged in
        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/login";
        }

        // Normalize empty strings to null so the query treats them as "no filter"
        if (keyword != null && keyword.trim().isEmpty()) keyword = null;
        if (location != null && location.trim().isEmpty()) location = null;

        List<House> houses;
        
        if (keyword != null || location != null || minPrice != null || maxPrice != null || bedrooms != null) {
            houses = houseService.searchAndFilter(keyword, location, minPrice, maxPrice, bedrooms);
        } else {
            houses = houseService.getAllHouses();
        }

        List<String> locations = houseService.getAllLocations();

        model.addAttribute("houses", houses);
        model.addAttribute("locations", locations);
        model.addAttribute("keyword", keyword);
        model.addAttribute("location", location);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("maxPrice", maxPrice);
        model.addAttribute("bedrooms", bedrooms);

        Long loggedInUserId = (Long) session.getAttribute("loggedInUserId");
        if (loggedInUserId != null) {
            List<Long> favoriteHouseIds = favoriteService.getUserFavoriteHouseIds(loggedInUserId);
            model.addAttribute("favoriteHouseIds", favoriteHouseIds);
        }

        return "index";
    }

    @GetMapping("/house/{id}")
    public String viewDetails(@PathVariable Long id, HttpSession session, Model model) {
        // Check if user is logged in
        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/login";
        }

        Optional<House> house = houseService.getHouseById(id);
        if (house.isPresent()) {
            model.addAttribute("house", house.get());
            
            Long loggedInUserId = (Long) session.getAttribute("loggedInUserId");
            if (loggedInUserId != null) {
                List<Long> favoriteHouseIds = favoriteService.getUserFavoriteHouseIds(loggedInUserId);
                model.addAttribute("isFavorite", favoriteHouseIds.contains(id));
            }
            
            return "details";
        }
        return "redirect:/";
    }
}
