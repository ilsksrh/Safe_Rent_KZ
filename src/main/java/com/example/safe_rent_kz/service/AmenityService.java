package com.example.safe_rent_kz.service;

import com.example.safe_rent_kz.dto.AmenityDto;

import java.util.List;

public interface AmenityService {

    List<AmenityDto> getAll();

    AmenityDto getById(Long id);

    AmenityDto addAmenity(AmenityDto amenityDto);

    AmenityDto updateAmenity(Long id, AmenityDto amenityDto);

    boolean deleteAmenity(Long id);
}