package tch.sme2d.nomde.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter               // Génère tous les getters/setters
@NoArgsConstructor            // Génère le constructeur vide
@AllArgsConstructor           // Génère un constructeur complet
@Builder                      // Permet Utilisateur.builder()...
@Entity
public class LogAction {

    @Id
    @GeneratedValue
    private UUID id;

    private String utilisateur;
    private String action;
    private LocalDateTime dateAction;

    @ManyToOne
    private Utilisateur utilisateurAction;

}

