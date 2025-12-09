package com.personalcolor.service.service;

import com.personalcolor.service.entity.ColorRecommend;
import com.personalcolor.service.repository.ColorRecommendRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ColorRecommendService {

    private final ColorRecommendRepository colorRecommendRepository;

    public List<ColorRecommend> getColorsByToneId(Long toneId) {
        return colorRecommendRepository.findByToneId(toneId);
    }

    public List<ColorRecommend> getAllColors() {
        return colorRecommendRepository.findAll();
    }
}