package tch.sme2d.nomde.entities;

import jakarta.persistence.Entity;
import lombok.*;

@Getter
@Setter               // Génère tous les getters/setters
@NoArgsConstructor            // Génère le constructeur vide
@AllArgsConstructor           // Génère un constructeur complet
@Builder                      // Permet Utilisateur.builder()...
@Entity
public class DirecteurGeneral extends Utilisateur {
}
