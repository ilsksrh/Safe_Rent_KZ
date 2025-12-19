package com.example.safe_rent_kz.mapper;

import com.example.safe_rent_kz.dto.AmenityDto;
import com.example.safe_rent_kz.models.Amenity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AmenityMapper {

    AmenityDto toDto(Amenity amenity);

    Amenity toEntity(AmenityDto dto);

    List<AmenityDto> toDtoList(List<Amenity> amenities);
}