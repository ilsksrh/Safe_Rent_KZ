package com.example.safe_rent_kz.service;

import com.example.safe_rent_kz.dto.PropertyDto;

import java.util.List;

public interface PropertyService {

    List<PropertyDto> getAll();

    PropertyDto getById(Long id);

    PropertyDto addProperty(PropertyDto propertyDto);

    PropertyDto updateProperty(Long id, PropertyDto propertyDto);

    boolean deleteProperty(Long id);
}