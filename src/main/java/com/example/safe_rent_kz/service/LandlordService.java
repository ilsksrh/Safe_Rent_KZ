package com.example.safe_rent_kz.service;

import com.example.safe_rent_kz.dto.LandlordDto;

import java.util.List;

public interface LandlordService {

    List<LandlordDto> getAll();

    LandlordDto getById(Long id);

    LandlordDto addLandlord(LandlordDto landlordDto);

    LandlordDto updateLandlord(Long id, LandlordDto landlordDto);

    boolean deleteLandlord(Long id);
}