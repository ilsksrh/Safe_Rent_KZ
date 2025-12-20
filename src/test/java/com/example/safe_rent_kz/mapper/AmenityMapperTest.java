package com.example.safe_rent_kz.mapper;

import com.example.safe_rent_kz.dto.AmenityDto;
import com.example.safe_rent_kz.models.Amenity;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class AmenityMapperTest {

    @Autowired
    private AmenityMapper amenityMapper;

    @Test
    void convertEntityToDtoTest() {
        Amenity amenity = new Amenity(1L, "test amenity");

        AmenityDto amenityDto = amenityMapper.toDto(amenity);

        Assertions.assertNotNull(amenityDto);
        Assertions.assertNotNull(amenityDto.getId());
        Assertions.assertNotNull(amenityDto.getName());

        Assertions.assertEquals(amenity.getId(), amenityDto.getId());
        Assertions.assertEquals("test amenity", amenityDto.getName());
    }

    @Test
    void convertDtoToEntityTest() {
        AmenityDto amenityDto = AmenityDto.builder()
                .id(1L)
                .name("test amenity 2")
                .build();

        Amenity amenity = amenityMapper.toEntity(amenityDto);

        Assertions.assertNotNull(amenity);
        Assertions.assertNotNull(amenity.getId());
        Assertions.assertNotNull(amenity.getName());

        Assertions.assertEquals(amenityDto.getId(), amenity.getId());
        Assertions.assertEquals("test amenity 2", amenity.getName());
    }

    @Test
    void convertEntityListToDtoListTest() {
        List<Amenity> amenityList = new ArrayList<>();
        amenityList.add(new Amenity(1L, "test amenity 3"));
        amenityList.add(new Amenity(2L, "test amenity 4"));
        amenityList.add(new Amenity(3L, "test amenity 5"));

        List<AmenityDto> amenityDtoList = amenityMapper.toDtoList(amenityList);

        Assertions.assertNotNull(amenityDtoList);
        Assertions.assertNotEquals(0, amenityDtoList.size());
        Assertions.assertEquals(amenityList.size(), amenityDtoList.size());

        for (int i = 0; i < amenityList.size(); i++) {
            Amenity amenity = amenityList.get(i);
            AmenityDto dto = amenityDtoList.get(i);

            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getName());

            Assertions.assertEquals(amenity.getId(), dto.getId());
            Assertions.assertEquals(amenity.getName(), dto.getName());
        }
    }
}