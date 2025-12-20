package com.example.safe_rent_kz.controllers;

import com.example.safe_rent_kz.dto.PropertyDto;
import com.example.safe_rent_kz.dto.ResponseDto;
import com.example.safe_rent_kz.service.PropertyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/property")
public class PropertyApi {

    private final PropertyService propertyService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(propertyService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        PropertyDto property = propertyService.getById(id);
        if (property == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseDto("Квартира с id " + id + " не найдена", false));
        }
        return ResponseEntity.ok(property);
    }

    @PostMapping
    public ResponseEntity<ResponseDto> addProperty(@RequestBody PropertyDto propertyDto) {
        PropertyDto added = propertyService.addProperty(propertyDto);

        if (added == null) {
            return ResponseEntity.badRequest()
                    .body(new ResponseDto("Адрес пустой или уже используется", false));
        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseDto("Квартира успешно добавлена", true));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProperty(@PathVariable Long id, @RequestBody PropertyDto propertyDto) {
        PropertyDto updated = propertyService.updateProperty(id, propertyDto);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseDto("Квартира с id " + id + " не найдена", false));
        }
        return ResponseEntity.ok(new ResponseDto("Квартира успешно обновлена", true));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteProperty(@PathVariable Long id) {
        boolean deleted = propertyService.deleteProperty(id);
        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseDto("Квартира с id " + id + " не найдена", false));
        }
        return ResponseEntity.ok(new ResponseDto("Квартира успешно удалена", true));
    }
}