package com.example.safe_rent_kz.repository;

import com.example.safe_rent_kz.models.Amenity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AmenityRepo extends JpaRepository<Amenity, Long> {
    Amenity findByName(String name);
}