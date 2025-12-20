package com.example.safe_rent_kz.repository;


import com.example.safe_rent_kz.models.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<AppUser, Long> {
    AppUser findByEmail(String email);
}
