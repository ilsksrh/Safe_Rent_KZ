package com.example.safe_rent_kz.service.impl;

import com.example.safe_rent_kz.dto.AmenityDto;
import com.example.safe_rent_kz.mapper.AmenityMapper;
import com.example.safe_rent_kz.models.Amenity;
import com.example.safe_rent_kz.repository.AmenityRepo;
import com.example.safe_rent_kz.service.AmenityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AmenityServiceImpl implements AmenityService {

    private final AmenityRepo amenityRepo;
    private final AmenityMapper amenityMapper;

    @Override
    public List<AmenityDto> getAll() {
        return amenityMapper.toDtoList(amenityRepo.findAll());
    }

    @Override
    public AmenityDto getById(Long id) {
        return amenityMapper.toDto(amenityRepo.findById(id).orElse(null));
    }

    @Override
    public AmenityDto addAmenity(AmenityDto amenityDto) {
        String name = amenityDto.getName();

        if (name == null || name.trim().isEmpty()) {
            return null;
        }

        String trimmedName = name.trim();
        if (amenityRepo.findByName(trimmedName) != null) {
            return null;
        }

        Amenity amenity = amenityMapper.toEntity(amenityDto);
        amenity.setName(trimmedName);
        Amenity saved = amenityRepo.save(amenity);
        return amenityMapper.toDto(saved);
    }

    @Override
    public AmenityDto updateAmenity(Long id, AmenityDto amenityDto) {
        Amenity existing = amenityRepo.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }

        String newName = amenityDto.getName();
        if (newName == null || newName.trim().isEmpty()) {
            return null;
        }

        String trimmedName = newName.trim();
        Amenity amenityWithSameName = amenityRepo.findByName(trimmedName);
        if (amenityWithSameName != null && !amenityWithSameName.getId().equals(id)) {
            return null;
        }

        existing.setName(trimmedName);
        Amenity saved = amenityRepo.save(existing);
        return amenityMapper.toDto(saved);
    }

    @Override
    public boolean deleteAmenity(Long id) {
        if (amenityRepo.existsById(id)) {
            amenityRepo.deleteById(id);
            return true;
        }
        return false;
    }
}