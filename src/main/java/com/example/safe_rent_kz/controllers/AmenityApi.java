package com.example.safe_rent_kz.controllers;

import com.example.safe_rent_kz.dto.AmenityDto;
import com.example.safe_rent_kz.dto.ResponseDto;
import com.example.safe_rent_kz.service.AmenityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/amenity")
public class AmenityApi {

    private final AmenityService amenityService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        return new ResponseEntity<>(amenityService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        AmenityDto amenity = amenityService.getById(id);
        if (amenity == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseDto("Удобство с id " + id + " не найдено", false));
        }
        return ResponseEntity.ok(amenity);
    }

    @PostMapping
    public ResponseEntity<?> addAmenity(@RequestBody AmenityDto amenityDto) {
        AmenityDto added = amenityService.addAmenity(amenityDto);
        if (added == null) {
            return ResponseEntity.badRequest()
                    .body(new ResponseDto("Название пустое или такое удобство уже существует", false));
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseDto("Удобство успешно создано", true));
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updateAmenity(@PathVariable Long id, @RequestBody AmenityDto amenityDto) {
        AmenityDto updated = amenityService.updateAmenity(id, amenityDto);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseDto("Удобство с id " + id + " не найдено", false));
        }
        return ResponseEntity.ok(new ResponseDto("Удобство успешно обновлено", true));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAmenity(@PathVariable Long id) {
        boolean deleted = amenityService.deleteAmenity(id);
        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseDto("Удобство с id " + id + " не найдено", false));
        }
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ResponseDto("Удобство успешно удалено", true));
    }
}