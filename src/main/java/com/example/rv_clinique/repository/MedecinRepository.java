package com.example.rv_clinique.repository;

import com.example.rv_clinique.entity.Medecin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedecinRepository extends JpaRepository<Medecin, Long> {
}