package tch.sme2d.nomde.entities;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter               // Génère tous les getters/setters
@NoArgsConstructor            // Génère le constructeur vide
@AllArgsConstructor           // Génère un constructeur complet
@Builder                      // Permet Utilisateur.builder()...
@Entity
public class Presence {

    @Id
    @GeneratedValue
    private UUID id;

    private LocalDate date;

    @Enumerated(EnumType.STRING)
    private StatutPresence statut;

    private Double heuresTravaillees;

    @ManyToOne
    private Employe employe;

    @ManyToOne
    private Chantier chantier;

}
