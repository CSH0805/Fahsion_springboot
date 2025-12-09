package com.personalcolor.service.service;

import com.personalcolor.service.entity.PersonalTone;
import com.personalcolor.service.repository.PersonalToneRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PersonalToneService {

    private final PersonalToneRepository personalToneRepository;

    public List<PersonalTone> getAllTones() {
        return personalToneRepository.findAll();
    }

    public PersonalTone getToneById(Long id) {
        return personalToneRepository.findById(id).orElse(null);
    }
}