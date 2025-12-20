package com.example.safe_rent_kz.repository;

import com.example.safe_rent_kz.models.Landlord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LandlordRepo extends JpaRepository<Landlord, Long> {
    Landlord findByEmail(String email);

    Landlord findByPhone(String phone);
}