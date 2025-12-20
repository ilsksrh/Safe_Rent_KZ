package com.example.safe_rent_kz.service;

import com.example.safe_rent_kz.dto.AmenityDto;
import com.example.safe_rent_kz.dto.LandlordDto;
import com.example.safe_rent_kz.dto.PropertyDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;
@SpringBootTest
public class PropertyServiceTest {

    @Autowired
    private PropertyService propertyService;

    @Autowired
    private LandlordService landlordService;

    @Autowired
    private AmenityService amenityService;

    @Test
    void getAllTest() {
        List<PropertyDto> dtos = propertyService.getAll();
        Assertions.assertNotNull(dtos);

        if (!dtos.isEmpty()) {
            for (PropertyDto dto : dtos) {
                Assertions.assertNotNull(dto.getId());
                Assertions.assertNotNull(dto.getTitle());
                Assertions.assertNotNull(dto.getLandlord());
                Assertions.assertNotNull(dto.getAmenities());
            }
        }
    }

    @Test
    void addTest() {

        long ts = System.currentTimeMillis();
        LandlordDto landlord = landlordService.addLandlord(LandlordDto.builder()
                .name("test name " + ts)
                .phone("+7708" + (10000000 + ts % 90000000))
                .email("test" + ts + "@gmail.com")
                .rating(4.7)
                .totalProperties(2)
                .build());

        AmenityDto amen1 = amenityService.addAmenity(AmenityDto.builder().name("test amenity1 " + ts).build());
        AmenityDto amen2 = amenityService.addAmenity(AmenityDto.builder().name("test amenity2 " + ts).build());

        PropertyDto dto = PropertyDto.builder()
                .title("test title " + ts)
                .description("test description")
                .price(BigDecimal.valueOf(450000))
                .deposit(BigDecimal.valueOf(450000))
                .address("test address " + ts)
                .city("Almaty")
                .rooms(2)
                .floor(8)
                .totalFloors(12)
                .area(72.5)
                .available(true)
                .landlord(landlord)
                .amenities(List.of(amen1, amen2))
                .build();

        PropertyDto added = propertyService.addProperty(dto);

        Assertions.assertNotNull(added);
        Assertions.assertNotNull(added.getId());
        Assertions.assertEquals("test title " + ts, added.getTitle());
        Assertions.assertNotNull(added.getLandlord());
        Assertions.assertEquals("test name " + ts, added.getLandlord().getName());
        Assertions.assertNotNull(added.getAmenities());
        Assertions.assertEquals(2, added.getAmenities().size());

        PropertyDto fromDb = propertyService.getById(added.getId());
        Assertions.assertNotNull(fromDb);
        Assertions.assertEquals(added.getId(), fromDb.getId());
    }
    @Test
    void updateTest() {
        List<PropertyDto> all = propertyService.getAll();
        if (all.isEmpty()) return;

        Long id = all.get(new Random().nextInt(all.size())).getId();

        PropertyDto updateDto = PropertyDto.builder()
                .id(id)
                .title("test title3")
                .price(BigDecimal.valueOf(420000))
                .available(false)
                .build();

        PropertyDto updated = propertyService.updateProperty(id, updateDto);

        Assertions.assertNotNull(updated);
        Assertions.assertEquals(id, updated.getId());
        Assertions.assertEquals("test title3", updated.getTitle());
        Assertions.assertEquals(BigDecimal.valueOf(420000), updated.getPrice());
        Assertions.assertFalse(updated.getAvailable());

        PropertyDto fromDb = propertyService.getById(id);
        Assertions.assertEquals("test title3", fromDb.getTitle());
    }

    @Test
    void deleteTest() {
        List<PropertyDto> all = propertyService.getAll();
        if (all.isEmpty()) return;

        Long id = all.get(new Random().nextInt(all.size())).getId();

        Assertions.assertTrue(propertyService.deleteProperty(id));
        Assertions.assertNull(propertyService.getById(id));
    }
}