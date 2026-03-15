package com.rental.houserental.repository;

import com.rental.houserental.entity.Favorite;
import com.rental.houserental.entity.House;
import com.rental.houserental.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    Optional<Favorite> findByUserAndHouse(User user, House house);
    List<Favorite> findByUser(User user);
    
    @Query("SELECT f.house.id FROM Favorite f WHERE f.user.id = :userId")
    List<Long> findFavoriteHouseIdsByUserId(Long userId);
}
