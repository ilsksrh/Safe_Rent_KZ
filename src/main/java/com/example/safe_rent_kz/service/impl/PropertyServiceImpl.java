package com.example.safe_rent_kz.service.impl;

import com.example.safe_rent_kz.dto.PropertyDto;
import com.example.safe_rent_kz.mapper.PropertyMapper;
import com.example.safe_rent_kz.models.Property;
import com.example.safe_rent_kz.repository.PropertyRepo;
import com.example.safe_rent_kz.service.PropertyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PropertyServiceImpl implements PropertyService {

    private final PropertyRepo propertyRepo;
    private final PropertyMapper propertyMapper;

    @Override
    public List<PropertyDto> getAll() {
        return propertyMapper.toDtoList(propertyRepo.findAll());
    }

    @Override
    public PropertyDto getById(Long id) {
        return propertyMapper.toDto(propertyRepo.findById(id).orElse(null));
    }

    @Override
    public PropertyDto addProperty(PropertyDto propertyDto) {

        String address = propertyDto.getAddress();
        if (address == null || address.trim().isEmpty()) {
            return null;
        }

        String trimmedAddress = address.trim();
        if (propertyRepo.findByAddress(trimmedAddress) != null) {
            return null;
        }

        propertyDto.setAddress(trimmedAddress);
        Property property = propertyMapper.toEntity(propertyDto);
        Property saved = propertyRepo.save(property);
        return propertyMapper.toDto(saved);
    }

    @Override
    public PropertyDto updateProperty(Long id, PropertyDto propertyDto) {
        Property existing = propertyRepo.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }

        if (propertyDto.getTitle() != null) {
            existing.setTitle(propertyDto.getTitle());
        }
        if (propertyDto.getDescription() != null) {
            existing.setDescription(propertyDto.getDescription());
        }
        if (propertyDto.getPrice() != null) {
            existing.setPrice(propertyDto.getPrice());
        }
        if (propertyDto.getDeposit() != null) {
            existing.setDeposit(propertyDto.getDeposit());
        }
        if (propertyDto.getAddress() != null && !propertyDto.getAddress().trim().isEmpty()) {
            String newAddress = propertyDto.getAddress().trim();
            Property withSameAddress = propertyRepo.findByAddress(newAddress);
            if (withSameAddress != null && !withSameAddress.getId().equals(id)) {
                return null;
            }
            existing.setAddress(newAddress);
        }
        if (propertyDto.getCity() != null) {
            existing.setCity(propertyDto.getCity());
        }
        if (propertyDto.getRooms() != null) {
            existing.setRooms(propertyDto.getRooms());
        }
        if (propertyDto.getFloor() != null) {
            existing.setFloor(propertyDto.getFloor());
        }
        if (propertyDto.getTotalFloors() != null) {
            existing.setTotalFloors(propertyDto.getTotalFloors());
        }
        if (propertyDto.getArea() != null) {
            existing.setArea(propertyDto.getArea());
        }
        if (propertyDto.getAvailable() != null) {
            existing.setAvailable(propertyDto.getAvailable());
        }

        Property saved = propertyRepo.save(existing);
        return propertyMapper.toDto(saved);
    }

    @Override
    public boolean deleteProperty(Long id) {
        if (propertyRepo.existsById(id)) {
            propertyRepo.deleteById(id);
            return true;
        }
        return false;
    }
}