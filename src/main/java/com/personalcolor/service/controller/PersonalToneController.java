package com.personalcolor.service.controller;

import com.personalcolor.service.entity.PersonalTone;
import com.personalcolor.service.service.PersonalToneService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tones")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PersonalToneController {

    private final PersonalToneService personalToneService;

    @GetMapping
    public List<PersonalTone> getAllTones() {
        return personalToneService.getAllTones();
    }

    @GetMapping("/{id}")
    public PersonalTone getToneById(@PathVariable Long id) {
        return personalToneService.getToneById(id);
    }
}