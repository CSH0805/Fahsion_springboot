package com.personalcolor.service.controller;

import com.personalcolor.service.entity.ColorRecommend;
import com.personalcolor.service.service.ColorRecommendService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/colors")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ColorRecommendController {

    private final ColorRecommendService colorRecommendService;

    @GetMapping
    public List<ColorRecommend> getAllColors() {
        return colorRecommendService.getAllColors();
    }

    @GetMapping("/tone/{toneId}")
    public List<ColorRecommend> getColorsByToneId(@PathVariable Long toneId) {
        return colorRecommendService.getColorsByToneId(toneId);
    }
}