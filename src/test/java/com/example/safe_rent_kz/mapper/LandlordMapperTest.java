package com.example.safe_rent_kz.mapper;

import com.example.safe_rent_kz.dto.LandlordDto;
import com.example.safe_rent_kz.models.Landlord;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class LandlordMapperTest {

    @Autowired
    private LandlordMapper landlordMapper;

    @Test
    void convertEntityToDtoTest() {
        Landlord landlord = new Landlord();
        landlord.setId(1L);
        landlord.setName("test name");
        landlord.setPhone("test phone");
        landlord.setEmail("test email");
        landlord.setRating(4.8);
        landlord.setTotalProperties(3);

        LandlordDto landlordDto = landlordMapper.toDto(landlord);

        Assertions.assertNotNull(landlordDto);
        Assertions.assertNotNull(landlordDto.getId());
        Assertions.assertNotNull(landlordDto.getName());
        Assertions.assertNotNull(landlordDto.getPhone());
        Assertions.assertNotNull(landlordDto.getEmail());

        Assertions.assertEquals(landlord.getId(), landlordDto.getId());
        Assertions.assertEquals("test name", landlordDto.getName());
        Assertions.assertEquals("test phone", landlordDto.getPhone());
        Assertions.assertEquals("test email", landlordDto.getEmail());
        Assertions.assertEquals(4.8, landlordDto.getRating());
        Assertions.assertEquals(3, landlordDto.getTotalProperties());
    }

    @Test
    void convertDtoToEntityTest() {
        LandlordDto landlordDto = LandlordDto.builder()
                .id(1L)
                .name("test name 2")
                .phone("test phone 2")
                .email("test email 2")
                .rating(4.9)
                .totalProperties(5)
                .build();

        Landlord landlord = landlordMapper.toEntity(landlordDto);

        Assertions.assertNotNull(landlord);
        Assertions.assertNotNull(landlord.getId());
        Assertions.assertNotNull(landlord.getName());
        Assertions.assertNotNull(landlord.getPhone());
        Assertions.assertNotNull(landlord.getEmail());

        Assertions.assertEquals(landlordDto.getId(), landlord.getId());
        Assertions.assertEquals("test name 2", landlord.getName());
        Assertions.assertEquals("test phone 2", landlord.getPhone());
        Assertions.assertEquals("test email 2", landlord.getEmail());
        Assertions.assertEquals(4.9, landlord.getRating());
        Assertions.assertEquals(5, landlord.getTotalProperties());
    }

    @Test
    void convertEntityListToDtoListTest() {
        List<Landlord> landlordList = new ArrayList<>();
        landlordList.add(new Landlord(1L, "test name 3", "test phone 3", "test email 3", 4.7, 2));
        landlordList.add(new Landlord(2L, "test name 4", "test phone 4", "test email 4", 5.0, 4));

        List<LandlordDto> landlordDtoList = landlordMapper.toDtoList(landlordList);

        Assertions.assertNotNull(landlordDtoList);
        Assertions.assertNotEquals(0, landlordDtoList.size());
        Assertions.assertEquals(landlordList.size(), landlordDtoList.size());

        for (int i = 0; i < landlordList.size(); i++) {
            Landlord landlord = landlordList.get(i);
            LandlordDto dto = landlordDtoList.get(i);

            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getName());
            Assertions.assertNotNull(dto.getPhone());
            Assertions.assertNotNull(dto.getEmail());

            Assertions.assertEquals(landlord.getId(), dto.getId());
            Assertions.assertEquals(landlord.getName(), dto.getName());
            Assertions.assertEquals(landlord.getPhone(), dto.getPhone());
            Assertions.assertEquals(landlord.getEmail(), dto.getEmail());
        }
    }
}