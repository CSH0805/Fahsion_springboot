package com.personalcolor.service.controller;

import com.personalcolor.service.entity.Clothes;
import com.personalcolor.service.service.ClothesService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/clothes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ClothesController {

    private final ClothesService clothesService;

    @GetMapping
    public List<Clothes> getAllClothes() {
        return clothesService.getAllClothes();
    }

    @GetMapping("/{id}")
    public Clothes getClothesById(@PathVariable Long id) {
        return clothesService.getClothesById(id);
    }

    @GetMapping("/color/{colorId}")
    public List<Clothes> getClothesByColorId(@PathVariable Long colorId) {
        return clothesService.getClothesByColorId(colorId);
    }
}