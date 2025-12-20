package com.example.safe_rent_kz.service;

import com.example.safe_rent_kz.dto.AmenityDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class AmenityServiceTest {

    @Autowired
    private AmenityService amenityService;

    @Test
    void getAllTest() {
        List<AmenityDto> dtos = amenityService.getAll();
        Assertions.assertNotNull(dtos);

        if (!dtos.isEmpty()) {
            for (AmenityDto dto : dtos) {
                Assertions.assertNotNull(dto.getId());
                Assertions.assertNotNull(dto.getName());
            }
        }
    }

    @Test
    void addTest() {
        long ts = System.currentTimeMillis();
        AmenityDto dto = AmenityDto.builder()
                .name("test amenity " + ts)
                .build();

        AmenityDto added = amenityService.addAmenity(dto);

        Assertions.assertNotNull(added);
        Assertions.assertNotNull(added.getId());
        Assertions.assertEquals("test amenity " + ts, added.getName());

        AmenityDto fromDb = amenityService.getById(added.getId());
        Assertions.assertEquals("test amenity " + ts, fromDb.getName());
    }

    @Test
    void updateTest() {
        long ts = System.currentTimeMillis();
        AmenityDto original = AmenityDto.builder()
                .name("original amenity " + ts)
                .build();
        AmenityDto added = amenityService.addAmenity(original);
        Assertions.assertNotNull(added);

        AmenityDto updateDto = AmenityDto.builder()
                .id(added.getId())
                .name("updated amenity " + ts)
                .build();

        AmenityDto updated = amenityService.updateAmenity(added.getId(), updateDto);

        Assertions.assertNotNull(updated);
        Assertions.assertEquals("updated amenity " + ts, updated.getName());

        AmenityDto fromDb = amenityService.getById(added.getId());
        Assertions.assertEquals("updated amenity " + ts, fromDb.getName());
    }

    @Test
    void deleteTest() {
        long ts = System.currentTimeMillis();
        AmenityDto dto = AmenityDto.builder()
                .name("delete amenity " + ts)
                .build();

        AmenityDto added = amenityService.addAmenity(dto);
        Assertions.assertNotNull(added);

        boolean deleted = amenityService.deleteAmenity(added.getId());
        Assertions.assertTrue(deleted);

        Assertions.assertNull(amenityService.getById(added.getId()));
    }
}