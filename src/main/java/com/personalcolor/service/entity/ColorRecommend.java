package com.personalcolor.service.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "COLOR_RECOMMEND")
@Getter
@Setter
public class ColorRecommend {

    @Id
    @Column(name = "COLOR_ID")
    private Long colorId;

    @Column(name = "TONE_ID", nullable = false)
    private Long toneId;

    @Column(name = "COLOR_NAME", nullable = false, length = 50)
    private String colorName;

    @ManyToOne
    @JoinColumn(name = "TONE_ID", insertable = false, updatable = false)
    private PersonalTone personalTone;
}