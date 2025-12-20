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

        if (!dtos.isEmpty()) {
            for (LandlordDto dto : dtos) {
                Assertions.assertNotNull(dto.getId());
                Assertions.assertNotNull(dto.getName());
                Assertions.assertNotNull(dto.getPhone());
                Assertions.assertNotNull(dto.getEmail());
            }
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
        long ts = System.currentTimeMillis();

        LandlordDto dto = LandlordDto.builder()
                .name("test name " + ts)
                .phone("+7700" + ts)
                .email("test" + ts + "@example.com")
                .rating(4.9)
                .totalProperties(4)
                .build();

        LandlordDto added = landlordService.addLandlord(dto);

        Assertions.assertNotNull(added);
        Assertions.assertNotNull(added.getId());
        Assertions.assertEquals("test name " + ts, added.getName());
        Assertions.assertEquals("+7700" + ts, added.getPhone());

        LandlordDto fromDb = landlordService.getById(added.getId());
        Assertions.assertEquals(added.getId(), fromDb.getId());
        Assertions.assertEquals("test name " + ts, fromDb.getName());
    }

    @Test
    void updateTest() {
        long ts = System.currentTimeMillis();
        LandlordDto original = LandlordDto.builder()
                .name("original name " + ts)
                .phone("+7701" + ts)
                .email("original" + ts + "@example.com")
                .build();

        LandlordDto added = landlordService.addLandlord(original);
        Assertions.assertNotNull(added);

        LandlordDto updateDto = LandlordDto.builder()
                .id(added.getId())
                .name("updated name " + ts)
                .rating(5.0)
                .build();

        LandlordDto updated = landlordService.updateLandlord(added.getId(), updateDto);

        Assertions.assertNotNull(updated);
        Assertions.assertEquals(added.getId(), updated.getId());
        Assertions.assertEquals("updated name " + ts, updated.getName());
        Assertions.assertEquals(5.0, updated.getRating());

        LandlordDto fromDb = landlordService.getById(added.getId());
        Assertions.assertEquals("updated name " + ts, fromDb.getName());
    }

    @Test
    void deleteTest() {
        long ts = System.currentTimeMillis();

        LandlordDto dto = LandlordDto.builder()
                .name("test landlord to delete " + ts)
                .phone("+7702" + ts)
                .email("delete" + ts + "@example.com")
                .build();

        LandlordDto added = landlordService.addLandlord(dto);
        Assertions.assertNotNull(added);

        boolean deleted = landlordService.deleteLandlord(added.getId());
        Assertions.assertTrue(deleted);

        Assertions.assertNull(landlordService.getById(added.getId()));
    }
}