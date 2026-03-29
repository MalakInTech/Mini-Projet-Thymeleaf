package com.example.rv_clinique.repository;

import com.example.rv_clinique.entity.RendezVous;
import com.example.rv_clinique.entity.Medecin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface RendezVousRepository extends JpaRepository<RendezVous, Long> {

    // Filtrer par statut
    List<RendezVous> findByStatut(String statut);

    // Filtrer par médecin
    List<RendezVous> findByMedecin(Medecin medecin);

    // Filtrer par date
    List<RendezVous> findByDateHeureBetween(LocalDateTime start, LocalDateTime end);
}