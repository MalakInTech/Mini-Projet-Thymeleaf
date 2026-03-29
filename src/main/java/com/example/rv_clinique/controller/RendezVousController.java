package com.example.rv_clinique.controller;


import com.example.rv_clinique.entity.*;
import com.example.rv_clinique.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Controller
public class RendezVousController {

    private final RendezVousRepository rdvRepo;
    private final PatientRepository patientRepo;
    private final MedecinRepository medecinRepo;

    public RendezVousController(RendezVousRepository rdvRepo,
                                PatientRepository patientRepo,
                                MedecinRepository medecinRepo) {
        this.rdvRepo = rdvRepo;
        this.patientRepo = patientRepo;
        this.medecinRepo = medecinRepo;
    }

    // 🏠 PAGE PRINCIPALE (liste RDV)
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("rdvs", rdvRepo.findAll());
        return "index";
    }

    // ➕ FORMULAIRE AJOUT RDV
    @GetMapping("/add-rdv")
    public String addRdvForm(Model model) {
        model.addAttribute("rdv", new RendezVous());
        model.addAttribute("patients", patientRepo.findAll());
        model.addAttribute("medecins", medecinRepo.findAll());
        return "add-rdv";
    }

    // 💾 SAUVEGARDE RDV
    @PostMapping("/save-rdv")
    public String saveRdv(@ModelAttribute RendezVous rdv) {

        rdv.setPatient(
                patientRepo.findById(rdv.getPatient().getId()).orElse(null)
        );

        rdv.setMedecin(
                medecinRepo.findById(rdv.getMedecin().getId()).orElse(null)
        );

        rdvRepo.save(rdv);

        return "redirect:/";
    }
    // ❌ ANNULER RDV (delete)
    @GetMapping("/delete-rdv/{id}")
    public String deleteRdv(@PathVariable Long id) {
        rdvRepo.deleteById(id);
        return "redirect:/";
    }

    // ✅ CHANGER STATUT
    @GetMapping("/update-status/{id}/{statut}")
    public String updateStatus(@PathVariable Long id, @PathVariable String statut) {
        RendezVous rdv = rdvRepo.findById(id).orElse(null);
        if (rdv != null) {
            rdv.setStatut(statut);
            rdvRepo.save(rdv);
        }
        return "redirect:/";
    }

    // 🔍 FILTRER PAR STATUT
    @GetMapping("/filter")
    public String filterByStatut(@RequestParam String statut, Model model) {
        model.addAttribute("rdvs", rdvRepo.findByStatut(statut));
        return "index";
    }

    // 📅 FILTRER PAR DATE
    @GetMapping("/filter-date")
    public String filterByDate(@RequestParam String start,
                               @RequestParam String end,
                               Model model) {

        LocalDateTime d1 = LocalDateTime.parse(start);
        LocalDateTime d2 = LocalDateTime.parse(end);

        model.addAttribute("rdvs", rdvRepo.findByDateHeureBetween(d1, d2));
        return "index";
    }

    // 👤 AJOUT PATIENT
    @GetMapping("/add-patient")
    public String addPatientForm(Model model) {
        model.addAttribute("patient", new Patient());
        return "add-patient";
    }

    @PostMapping("/save-patient")
    public String savePatient(@ModelAttribute Patient patient) {
        patientRepo.save(patient);
        return "redirect:/";
    }

    // 👨‍⚕️ AJOUT MEDECIN
    @GetMapping("/add-medecin")
    public String addMedecinForm(Model model) {
        model.addAttribute("medecin", new Medecin());
        return "add-medecin";
    }

    @PostMapping("/save-medecin")
    public String saveMedecin(@ModelAttribute Medecin medecin) {
        medecinRepo.save(medecin);
        return "redirect:/";
    }

    // 📊 STATISTIQUES (simple)
    @GetMapping("/stats")
    public String stats(Model model) {
        List<RendezVous> all = rdvRepo.findAll();

        long confirmes = all.stream().filter(r -> "CONFIRME".equals(r.getStatut())).count();
        long absents = all.stream().filter(r -> "ABSENT".equals(r.getStatut())).count();

        model.addAttribute("confirmes", confirmes);
        model.addAttribute("absents", absents);

        return "stats";
    }
}