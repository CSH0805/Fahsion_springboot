package com.personalcolor.service.repository;

import com.personalcolor.service.entity.ColorRecommend;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ColorRecommendRepository extends JpaRepository<ColorRecommend, Long> {
    List<ColorRecommend> findByToneId(Long toneId);
}