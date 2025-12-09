package com.personalcolor.service.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "CLOTHES")
@Getter
@Setter
public class Clothes {

    @Id
    @Column(name = "CLOTHES_ID")
    private Long clothesId;

    @Column(name = "COLOR_ID", nullable = false)
    private Long colorId;

    @Column(name = "CLOTHES_NAME", nullable = false, length = 100)
    private String clothesName;

    @Column(name = "CLOTHES_CATEGORY", length = 50)
    private String clothesCategory;

    @Column(name = "CLOTHES_SIZE", length = 20)
    private String clothesSize;

    @Column(name = "CLOTHES_COLOR", length = 50)
    private String clothesColor;

    @Column(name = "PRICE")
    private Long price;

    @Column(name = "DESCRIPTION", length = 300)
    private String description;

    @ManyToOne
    @JoinColumn(name = "COLOR_ID", insertable = false, updatable = false)
    private ColorRecommend colorRecommend;
}