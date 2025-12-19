package com.example.safe_rent_kz.mapper;

import com.example.safe_rent_kz.dto.LandlordDto;
import com.example.safe_rent_kz.models.Landlord;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LandlordMapper {

    LandlordDto toDto(Landlord landlord);

    Landlord toEntity(LandlordDto dto);

    List<LandlordDto> toDtoList(List<Landlord> landlords);
}