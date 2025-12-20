package com.example.safe_rent_kz.controllers;

import com.example.safe_rent_kz.dto.LandlordDto;
import com.example.safe_rent_kz.dto.ResponseDto;
import com.example.safe_rent_kz.service.LandlordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/landlord")
public class LandlordApi {

    private final LandlordService landlordService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(landlordService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        LandlordDto landlord = landlordService.getById(id);
        if (landlord == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseDto("Арендодатель с id " + id + " не найден", false));
        }
        return ResponseEntity.ok(landlord);
    }

    @PostMapping
    public ResponseEntity<?> addLandlord(@RequestBody LandlordDto landlordDto) {
        LandlordDto added = landlordService.addLandlord(landlordDto);
        if (added == null) {
            return ResponseEntity.badRequest()
                    .body(new ResponseDto("Email или телефон уже используется, или поля пустые", false));
        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseDto("Арендодатель успешно создан", true));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateLandlord(@PathVariable Long id, @RequestBody LandlordDto landlordDto) {
        LandlordDto updated = landlordService.updateLandlord(id, landlordDto);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseDto("Арендодатель с id " + id + " не найден", false));
        }
        return ResponseEntity.ok(new ResponseDto("Арендодатель успешно обновлён", true));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteLandlord(@PathVariable Long id) {
        boolean deleted = landlordService.deleteLandlord(id);
        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseDto("Арендодатель с id " + id + " не найден", false));
        }
        return ResponseEntity.ok(new ResponseDto("Арендодатель успешно удалён", true));
    }
}