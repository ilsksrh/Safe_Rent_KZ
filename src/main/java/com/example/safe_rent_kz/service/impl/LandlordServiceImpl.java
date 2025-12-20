package com.example.safe_rent_kz.service.impl;

import com.example.safe_rent_kz.dto.LandlordDto;
import com.example.safe_rent_kz.mapper.LandlordMapper;
import com.example.safe_rent_kz.models.Landlord;
import com.example.safe_rent_kz.repository.LandlordRepo;
import com.example.safe_rent_kz.service.LandlordService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LandlordServiceImpl implements LandlordService {

    private final LandlordRepo landlordRepo;
    private final LandlordMapper landlordMapper;

    @Override
    public List<LandlordDto> getAll() {
        return landlordMapper.toDtoList(landlordRepo.findAll());
    }

    @Override
    public LandlordDto getById(Long id) {
        return landlordMapper.toDto(landlordRepo.findById(id).orElse(null));
    }

    @Override
    public LandlordDto addLandlord(LandlordDto landlordDto) {
        String email = landlordDto.getEmail();
        String phone = landlordDto.getPhone();

        if (email == null || email.trim().isEmpty() || phone == null || phone.trim().isEmpty()) {
            return null;
        }

        String trimmedEmail = email.trim();
        String trimmedPhone = phone.trim();

        if (landlordRepo.findByEmail(trimmedEmail) != null) {
            return null;
        }
        if (landlordRepo.findByPhone(trimmedPhone) != null) {
            return null;
        }

        Landlord landlord = landlordMapper.toEntity(landlordDto);
        landlord.setEmail(trimmedEmail);
        landlord.setPhone(trimmedPhone);

        Landlord saved = landlordRepo.save(landlord);
        return landlordMapper.toDto(saved);
    }

    @Override
    public LandlordDto updateLandlord(Long id, LandlordDto landlordDto) {
        Landlord landlord = landlordRepo.findById(id).orElse(null);
        if (landlord == null) {
            return null;
        }

        landlord.setName(landlordDto.getName());
        if (landlordDto.getEmail() != null && !landlordDto.getEmail().trim().isEmpty()) {
            landlord.setEmail(landlordDto.getEmail().trim());
        }
        if (landlordDto.getPhone() != null && !landlordDto.getPhone().trim().isEmpty()) {
            landlord.setPhone(landlordDto.getPhone().trim());
        }
        landlord.setRating(landlordDto.getRating());
        landlord.setTotalProperties(landlordDto.getTotalProperties());

        Landlord saved = landlordRepo.save(landlord);
        return landlordMapper.toDto(saved);
    }

    @Override
    public boolean deleteLandlord(Long id) {
        if (landlordRepo.existsById(id)) {
            landlordRepo.deleteById(id);
            return true;
        }
        return false;
    }
}