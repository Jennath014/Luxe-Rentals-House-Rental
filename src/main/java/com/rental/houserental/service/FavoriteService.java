package com.rental.houserental.service;

import com.rental.houserental.entity.Favorite;
import com.rental.houserental.entity.House;
import com.rental.houserental.entity.User;
import com.rental.houserental.repository.FavoriteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FavoriteService {

    @Autowired
    private FavoriteRepository favoriteRepository;

    public boolean toggleFavorite(User user, House house) {
        Optional<Favorite> existingFav = favoriteRepository.findByUserAndHouse(user, house);
        if (existingFav.isPresent()) {
            favoriteRepository.delete(existingFav.get());
            return false; // Removed
        } else {
            Favorite favorite = new Favorite(user, house);
            favoriteRepository.save(favorite);
            return true; // Added
        }
    }

    public List<Favorite> getUserFavorites(User user) {
        return favoriteRepository.findByUser(user);
    }
    
    public List<Long> getUserFavoriteHouseIds(Long userId) {
        return favoriteRepository.findFavoriteHouseIdsByUserId(userId);
    }
}
