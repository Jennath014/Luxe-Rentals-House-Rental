package com.rental.houserental.controller;

import com.rental.houserental.entity.Favorite;
import com.rental.houserental.entity.House;
import com.rental.houserental.entity.User;
import com.rental.houserental.service.FavoriteService;
import com.rental.houserental.service.HouseService;
import com.rental.houserental.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/favorites")
public class FavoriteController {

    @Autowired
    private FavoriteService favoriteService;

    @Autowired
    private HouseService houseService;

    @Autowired
    private UserService userService;

    @PostMapping("/toggle/{houseId}")
    public String toggleFavorite(@PathVariable Long houseId, HttpSession session, HttpServletRequest request) {
        Long userId = (Long) session.getAttribute("loggedInUserId");
        if (userId == null) {
            return "redirect:/login";
        }

        Optional<User> userOpt = userService.getUserById(userId);
        Optional<House> houseOpt = houseService.getHouseById(houseId);

        if (userOpt.isPresent() && houseOpt.isPresent()) {
            favoriteService.toggleFavorite(userOpt.get(), houseOpt.get());
        }

        // Redirect back to the page the request came from
        String referer = request.getHeader("Referer");
        return "redirect:" + (referer != null ? referer : "/");
    }

    @GetMapping
    public String viewFavorites(HttpSession session, Model model) {
        Long userId = (Long) session.getAttribute("loggedInUserId");
        if (userId == null) {
            return "redirect:/login";
        }

        Optional<User> userOpt = userService.getUserById(userId);
        if (userOpt.isPresent()) {
            List<Favorite> favorites = favoriteService.getUserFavorites(userOpt.get());
            model.addAttribute("favorites", favorites);
            return "favorites";
        }
        
        return "redirect:/";
    }
}
