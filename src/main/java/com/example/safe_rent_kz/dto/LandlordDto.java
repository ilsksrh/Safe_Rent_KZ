package com.example.safe_rent_kz.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LandlordDto {

    private Long id;

    private String name;
    private String phone;
    private String email;
    private Double rating;
    private Integer totalProperties;
}