package com.example.rv_clinique.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RendezVous {

    @Id
    @GeneratedValue
    private Long id;

    private LocalDateTime dateHeure;
    private String statut; // CONFIRME, ANNULE, ABSENT
    private String motif;

    @ManyToOne
    private Patient patient;

    @ManyToOne
    private Medecin medecin;
}