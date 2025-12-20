package com.example.safe_rent_kz.mapper;

import com.example.safe_rent_kz.dto.AmenityDto;
import com.example.safe_rent_kz.dto.LandlordDto;
import com.example.safe_rent_kz.dto.PropertyDto;
import com.example.safe_rent_kz.models.Amenity;
import com.example.safe_rent_kz.models.Landlord;
import com.example.safe_rent_kz.models.Property;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

@SpringBootTest
public class PropertyMapperTest {

    @Autowired
    private PropertyMapper propertyMapper;

    @Test
    void convertEntityToDtoTest() {
        Landlord landlord = new Landlord(1L, "test landlord name", "test phone", "test email", 4.5, 2);

        List<Amenity> amenities = List.of(
                new Amenity(1L, "test amenity 1"),
                new Amenity(2L, "test amenity 2")
        );

        Property property = new Property();
        property.setId(1L);
        property.setTitle("test title");
        property.setDescription("test description");
        property.setPrice(BigDecimal.valueOf(300000));
        property.setDeposit(BigDecimal.valueOf(300000));
        property.setAddress("test address");
        property.setCity("test city");
        property.setRooms(2);
        property.setFloor(5);
        property.setTotalFloors(10);
        property.setArea(60.0);
        property.setAvailable(true);
        property.setLandlord(landlord);
        property.setAmenities(amenities);

        PropertyDto propertyDto = propertyMapper.toDto(property);

        Assertions.assertNotNull(propertyDto);
        Assertions.assertNotNull(propertyDto.getId());
        Assertions.assertNotNull(propertyDto.getTitle());
        Assertions.assertNotNull(propertyDto.getLandlord());
        Assertions.assertNotNull(propertyDto.getAmenities());

        Assertions.assertEquals(property.getId(), propertyDto.getId());
        Assertions.assertEquals("test title", propertyDto.getTitle());
        Assertions.assertEquals("test description", propertyDto.getDescription());
        Assertions.assertEquals(BigDecimal.valueOf(300000), propertyDto.getPrice());
        Assertions.assertEquals("test address", propertyDto.getAddress());

        Assertions.assertEquals("test landlord name", propertyDto.getLandlord().getName());
        Assertions.assertEquals("test phone", propertyDto.getLandlord().getPhone());

        Assertions.assertEquals(2, propertyDto.getAmenities().size());
        Assertions.assertEquals("test amenity 1", propertyDto.getAmenities().get(0).getName());
        Assertions.assertEquals("test amenity 2", propertyDto.getAmenities().get(1).getName());
    }

    @Test
    void convertDtoToEntityTest() {
        LandlordDto landlordDto = LandlordDto.builder()
                .id(1L)
                .name("test landlord name 2")
                .phone("test phone 2")
                .email("test email 2")
                .build();

        List<AmenityDto> amenityDtos = List.of(
                AmenityDto.builder().id(1L).name("test amenity 3").build(),
                AmenityDto.builder().id(2L).name("test amenity 4").build()
        );

        PropertyDto propertyDto = PropertyDto.builder()
                .id(1L)
                .title("test title 2")
                .description("test description 2")
                .price(BigDecimal.valueOf(400000))
                .deposit(BigDecimal.valueOf(400000))
                .address("test address 2")
                .city("test city 2")
                .rooms(3)
                .floor(7)
                .totalFloors(12)
                .area(80.0)
                .available(false)
                .landlord(landlordDto)
                .amenities(amenityDtos)
                .build();

        Property property = propertyMapper.toEntity(propertyDto);

        Assertions.assertNotNull(property);
        Assertions.assertNotNull(property.getId());
        Assertions.assertNotNull(property.getTitle());
        Assertions.assertNotNull(property.getLandlord());
        Assertions.assertNotNull(property.getAmenities());

        Assertions.assertEquals(propertyDto.getId(), property.getId());
        Assertions.assertEquals("test title 2", property.getTitle());
        Assertions.assertEquals("test description 2", property.getDescription());
        Assertions.assertEquals(BigDecimal.valueOf(400000), property.getPrice());
        Assertions.assertEquals("test address 2", property.getAddress());

        Assertions.assertEquals("test landlord name 2", property.getLandlord().getName());
        Assertions.assertEquals("test phone 2", property.getLandlord().getPhone());

        Assertions.assertEquals(2, property.getAmenities().size());
        Assertions.assertEquals("test amenity 3", property.getAmenities().get(0).getName());
        Assertions.assertEquals("test amenity 4", property.getAmenities().get(1).getName());
    }

    @Test
    void convertEntityListToDtoListTest() {
        List<Property> propertyList = List.of(
                new Property(1L, "test title 3", "test description 3", BigDecimal.valueOf(350000), BigDecimal.valueOf(350000),
                        "test address 3", "test city 3", 1, 3, 5, 45.0, true,
                        new Landlord(1L, "test landlord 3", "test phone 3", "test email 3", 4.6, 1),
                        List.of(new Amenity(1L, "test amenity 5"), new Amenity(2L, "test amenity 6"))),

                new Property(2L, "test title 4", "test description 4", BigDecimal.valueOf(500000), BigDecimal.valueOf(500000),
                        "test address 4", "test city 4", 3, 10, 15, 100.0, true,
                        new Landlord(2L, "test landlord 4", "test phone 4", "test email 4", 4.9, 3),
                        List.of(new Amenity(3L, "test amenity 7"), new Amenity(4L, "test amenity 8")))
        );

        List<PropertyDto> propertyDtoList = propertyMapper.toDtoList(propertyList);

        Assertions.assertNotNull(propertyDtoList);
        Assertions.assertEquals(2, propertyDtoList.size());

        PropertyDto dto1 = propertyDtoList.get(0);
        Assertions.assertEquals("test title 3", dto1.getTitle());
        Assertions.assertEquals("test address 3", dto1.getAddress());
        Assertions.assertEquals("test landlord 3", dto1.getLandlord().getName());
        Assertions.assertEquals(2, dto1.getAmenities().size());

        PropertyDto dto2 = propertyDtoList.get(1);
        Assertions.assertEquals("test title 4", dto2.getTitle());
        Assertions.assertEquals("test address 4", dto2.getAddress());
        Assertions.assertEquals("test landlord 4", dto2.getLandlord().getName());
        Assertions.assertEquals(2, dto2.getAmenities().size());
    }
}