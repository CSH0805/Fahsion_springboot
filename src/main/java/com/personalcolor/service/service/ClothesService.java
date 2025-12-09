package com.personalcolor.service.service;

import com.personalcolor.service.entity.Clothes;
import com.personalcolor.service.repository.ClothesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ClothesService {

    private final ClothesRepository clothesRepository;

    public List<Clothes> getClothesByColorId(Long colorId) {
        return clothesRepository.findByColorId(colorId);
    }

    public List<Clothes> getAllClothes() {
        return clothesRepository.findAll();
    }

    public Clothes getClothesById(Long id) {
        return clothesRepository.findById(id).orElse(null);
    }
}