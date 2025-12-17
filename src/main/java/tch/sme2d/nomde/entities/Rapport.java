package tch.sme2d.nomde.entities;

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
public class Rapport {

    @Id
    @GeneratedValue
    private UUID id;

    private String type;  // hebdomadaire / mensuel
    private LocalDate dateGeneration;

    private String fichierPDF; // path file

    @ManyToOne
    private Chantier chantier;

    @ManyToOne
    private DirecteurGeneral directeurGeneral;

}

