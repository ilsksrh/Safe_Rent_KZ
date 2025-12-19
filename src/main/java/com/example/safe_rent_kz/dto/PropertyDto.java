package com.example.safe_rent_kz.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PropertyDto {

    private Long id;

    private String title;
    private String description;
    private BigDecimal price;
    private BigDecimal deposit;
    private String address;
    private String city;
    private Integer rooms;
    private Integer floor;
    private Integer totalFloors;
    private Double area;
    private Boolean available;

    private LandlordDto landlord;

    private List<AmenityDto> amenities = new ArrayList<>();
}