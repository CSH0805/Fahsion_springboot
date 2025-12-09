package com.personalcolor.service.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "PERSONAL_TONE")
@Getter
@Setter
public class PersonalTone {

    @Id
    @Column(name = "TONE_ID")
    private Long toneId;

    @Column(name = "TONE_NAME", nullable = false, length = 50)
    private String toneName;
}