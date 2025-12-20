package com.example.safe_rent_kz.service;

import com.example.safe_rent_kz.dto.AmenityDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Random;

@SpringBootTest
public class AmenityServiceTest {

    @Autowired
    private AmenityService amenityService;

    @Test
    void getAllTest() {
        List<AmenityDto> dtos = amenityService.getAll();
        Assertions.assertNotNull(dtos);
        Assertions.assertNotEquals(0, dtos.size());

        for (AmenityDto dto : dtos) {
            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getName());
        }
    }

    @Test
    void getByIdTest() {
        List<AmenityDto> all = amenityService.getAll();
        if (all.isEmpty()) return;

        Long id = all.get(new Random().nextInt(all.size())).getId();
        AmenityDto dto = amenityService.getById(id);

        Assertions.assertNotNull(dto);
        Assertions.assertNotNull(dto.getId());
        Assertions.assertNotNull(dto.getName());

        Assertions.assertNull(amenityService.getById(-1L));
    }

    @Test
    void addTest() {
        AmenityDto dto = AmenityDto.builder()
                .name("test amenity 23456")
                .build();

        AmenityDto added = amenityService.addAmenity(dto);

        Assertions.assertNotNull(added);
        Assertions.assertNotNull(added.getId());
        Assertions.assertEquals("test amenity 23456", added.getName());

        AmenityDto fromDb = amenityService.getById(added.getId());
        Assertions.assertEquals(added.getId(), fromDb.getId());
        Assertions.assertEquals("test amenity 23456", fromDb.getName());
    }

    @Test
    void updateTest() {
        List<AmenityDto> all = amenityService.getAll();
        if (all.isEmpty()) return;

        Long id = all.get(new Random().nextInt(all.size())).getId();

        AmenityDto updateDto = AmenityDto.builder()
                .id(id)
                .name("updated amenity 3245")
                .build();

        AmenityDto updated = amenityService.updateAmenity(id, updateDto);

        Assertions.assertNotNull(updated);
        Assertions.assertEquals(id, updated.getId());
        Assertions.assertEquals("updated amenity 3245", updated.getName());

        AmenityDto fromDb = amenityService.getById(id);
        Assertions.assertEquals("updated amenity 3245", fromDb.getName());
    }

    @Test
    void deleteTest() {
        List<AmenityDto> all = amenityService.getAll();
        if (all.isEmpty()) return;

        Long id = all.get(new Random().nextInt(all.size())).getId();

        Assertions.assertTrue(amenityService.deleteAmenity(id));
        Assertions.assertNull(amenityService.getById(id));
    }
}