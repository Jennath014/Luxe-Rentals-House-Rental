package com.rental.houserental.repository;

import com.rental.houserental.entity.House;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface HouseRepository extends JpaRepository<House, Long> {

    // Advanced search based on keywords (matching title or location)
    @Query("SELECT h FROM House h WHERE " +
           "(:keyword IS NULL OR :keyword = '' OR LOWER(h.title) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(h.location) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "AND (:location IS NULL OR :location = '' OR h.location = :location) " +
           "AND (:minPrice IS NULL OR h.price >= :minPrice) " +
           "AND (:maxPrice IS NULL OR h.price <= :maxPrice) " +
           "AND (:bedrooms IS NULL OR h.bedrooms = :bedrooms)")
    List<House> searchAndFilter(
            @Param("keyword") String keyword,
            @Param("location") String location,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice,
            @Param("bedrooms") Integer bedrooms);
    
    // Get unique locations for the filter dropdown
    @Query("SELECT DISTINCT h.location FROM House h WHERE h.location IS NOT NULL ORDER BY h.location")
    List<String> findDistinctLocations();
}
