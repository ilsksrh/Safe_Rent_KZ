package com.example.safe_rent_kz.repository;


import com.example.safe_rent_kz.models.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface PermissionRepo extends JpaRepository<Permission, Long> {
    Permission findByName(String name);

}