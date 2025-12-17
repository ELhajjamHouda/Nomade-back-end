package tch.sme2d.nomde.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter               // Génère tous les getters/setters
@NoArgsConstructor            // Génère le constructeur vide
@AllArgsConstructor           // Génère un constructeur complet
@Builder                      // Permet Utilisateur.builder()...
@Entity
public class ChefChantier extends Utilisateur {

    @OneToMany(mappedBy = "chefChantier", cascade = CascadeType.ALL)
    private List<Chantier> chantiers;


}
