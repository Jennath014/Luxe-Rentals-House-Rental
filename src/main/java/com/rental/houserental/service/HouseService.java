package com.rental.houserental.service;

import com.rental.houserental.entity.House;
import com.rental.houserental.repository.HouseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class HouseService {

    @Autowired
    private HouseRepository houseRepository;

    private final String UPLOAD_DIR = "uploads/";

    public HouseService() {
        try {
            Files.createDirectories(Paths.get(UPLOAD_DIR));
        } catch (IOException e) {
            throw new RuntimeException("Could not initialize storage", e);
        }
    }

    public List<House> getAllHouses() {
        return houseRepository.findAll();
    }

    public Optional<House> getHouseById(Long id) {
        return houseRepository.findById(id);
    }

    public List<House> searchAndFilter(String keyword, String location, BigDecimal minPrice, BigDecimal maxPrice, Integer bedrooms) {
        return houseRepository.searchAndFilter(keyword, location, minPrice, maxPrice, bedrooms);
    }

    public List<String> getAllLocations() {
        return houseRepository.findDistinctLocations();
    }

    public House saveHouse(House house, MultipartFile imageFile, MultipartFile[] extraImageFiles) throws IOException {
        if (imageFile != null && !imageFile.isEmpty()) {
            String fileName = UUID.randomUUID().toString() + "_" + imageFile.getOriginalFilename();
            Path filePath = Paths.get(UPLOAD_DIR, fileName);
            Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            house.setImageUrl("/uploads/" + fileName);
        }

        if (extraImageFiles != null && extraImageFiles.length > 0) {
            for (MultipartFile file : extraImageFiles) {
                if (!file.isEmpty()) {
                    String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
                    Path filePath = Paths.get(UPLOAD_DIR, fileName);
                    Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
                    com.rental.houserental.entity.HouseImage houseImage = new com.rental.houserental.entity.HouseImage(house, "/uploads/" + fileName);
                    house.getExtraImages().add(houseImage);
                }
            }
        }
        
        return houseRepository.save(house);
    }
    
    public House updateHouse(House house, MultipartFile imageFile, MultipartFile[] extraImageFiles) throws IOException {
        Optional<House> existingHouseOpt = houseRepository.findById(house.getId());
        if (existingHouseOpt.isPresent()) {
            House existingHouse = existingHouseOpt.get();
            if (imageFile != null && !imageFile.isEmpty()) {
                // Delete old image if needed (optional)
                String fileName = UUID.randomUUID().toString() + "_" + imageFile.getOriginalFilename();
                Path filePath = Paths.get(UPLOAD_DIR, fileName);
                Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
                house.setImageUrl("/uploads/" + fileName);
            } else {
                // keep the existing image if no new image is provided
                house.setImageUrl(existingHouse.getImageUrl());
            }

            // keep existing extra images
            house.getExtraImages().clear();
            house.getExtraImages().addAll(existingHouse.getExtraImages());
            for (com.rental.houserental.entity.HouseImage hi : house.getExtraImages()) {
                hi.setHouse(house);
            }

            if (extraImageFiles != null && extraImageFiles.length > 0) {
                for (MultipartFile file : extraImageFiles) {
                    if (!file.isEmpty()) {
                        String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
                        Path filePath = Paths.get(UPLOAD_DIR, fileName);
                        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
                        com.rental.houserental.entity.HouseImage houseImage = new com.rental.houserental.entity.HouseImage(house, "/uploads/" + fileName);
                        house.getExtraImages().add(houseImage);
                    }
                }
            }
        }
        return houseRepository.save(house);
    }

    public void deleteHouse(Long id) {
        houseRepository.deleteById(id);
    }
}
