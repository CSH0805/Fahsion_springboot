package com.personalcolor.service.repository;

import com.personalcolor.service.entity.PersonalTone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonalToneRepository extends JpaRepository<PersonalTone, Long> {
}