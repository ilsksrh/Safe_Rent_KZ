package com.example.safe_rent_kz.mapper;

import com.example.safe_rent_kz.dto.PropertyDto;
import com.example.safe_rent_kz.models.Property;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {LandlordMapper.class, AmenityMapper.class})
public interface PropertyMapper {

    PropertyDto toDto(Property property);
    Property toEntity(PropertyDto propertyDto);
    List<PropertyDto> toDtoList(List<Property> properties);
}