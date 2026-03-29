package com.example.rv_clinique.repository;

import com.example.rv_clinique.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
