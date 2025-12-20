package com.example.safe_rent_kz.service;

import com.example.safe_rent_kz.dto.LandlordDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Random;

@SpringBootTest
public class LandlordServiceTest {

    @Autowired
    private LandlordService landlordService;

    @Test
    void getAllTest() {
        List<LandlordDto> dtos = landlordService.getAll();
        Assertions.assertNotNull(dtos);
        Assertions.assertNotEquals(0, dtos.size());

        for (LandlordDto dto : dtos) {
            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getName());
            Assertions.assertNotNull(dto.getPhone());
            Assertions.assertNotNull(dto.getEmail());
        }
    }

    @Test
    void getByIdTest() {
        List<LandlordDto> all = landlordService.getAll();
        if (all.isEmpty()) return;

        Long id = all.get(new Random().nextInt(all.size())).getId();
        LandlordDto dto = landlordService.getById(id);

        Assertions.assertNotNull(dto);
        Assertions.assertNotNull(dto.getId());
        Assertions.assertNotNull(dto.getName());

        Assertions.assertNull(landlordService.getById(-1L));
    }

    @Test
    void addTest() {
        LandlordDto dto = LandlordDto.builder()
                .name("test name")
                .phone("test phone")
                .email("test email")
                .rating(4.9)
                .totalProperties(4)
                .build();

        LandlordDto added = landlordService.addLandlord(dto);

        Assertions.assertNotNull(added);
        Assertions.assertNotNull(added.getId());
        Assertions.assertEquals("test name", added.getName());
        Assertions.assertEquals("test phone", added.getPhone());

        LandlordDto fromDb = landlordService.getById(added.getId());
        Assertions.assertEquals(added.getId(), fromDb.getId());
        Assertions.assertEquals("test name", fromDb.getName());
    }

    @Test
    void updateTest() {
        List<LandlordDto> all = landlordService.getAll();
        if (all.isEmpty()) return;

        Long id = all.get(new Random().nextInt(all.size())).getId();

        LandlordDto updateDto = LandlordDto.builder()
                .id(id)
                .name("test name updated")
                .rating(5.0)
                .build();

        LandlordDto updated = landlordService.updateLandlord(id, updateDto);

        Assertions.assertNotNull(updated);
        Assertions.assertEquals(id, updated.getId());
        Assertions.assertEquals("test name updated", updated.getName());

        LandlordDto fromDb = landlordService.getById(id);
        Assertions.assertEquals("test name updated", fromDb.getName());
    }

    @Test
    void deleteTest() {
        List<LandlordDto> all = landlordService.getAll();
        if (all.isEmpty()) return;

        Long id = all.get(new Random().nextInt(all.size())).getId();

        Assertions.assertTrue(landlordService.deleteLandlord(id));
        Assertions.assertNull(landlordService.getById(id));
    }
}