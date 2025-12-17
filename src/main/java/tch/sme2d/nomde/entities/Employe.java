package tch.sme2d.nomde.entities;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.UUID;

import java.util.UUID;
import java.util.List;

@Getter
@Setter               // Génère tous les getters/setters
@NoArgsConstructor            // Génère le constructeur vide
@AllArgsConstructor           // Génère un constructeur complet
@Builder                      // Permet Utilisateur.builder()...
@Entity
public class Employe {

    @Id
    @GeneratedValue
    private UUID id;

    private String nom;
    private String prenom;
    private String fonction;
    private Boolean actif = true;

    @ManyToOne
    private Chantier chantier;

    @OneToMany(mappedBy = "employe", cascade = CascadeType.ALL)
    private List<Presence> presences;


}
