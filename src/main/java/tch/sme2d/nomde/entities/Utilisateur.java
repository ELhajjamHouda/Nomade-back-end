package tch.sme2d.nomde.entities;

import jakarta.persistence.*;
import lombok.*;
import tch.sme2d.nomde.entities.LogAction;
import tch.sme2d.nomde.entities.Role;

import java.util.UUID;
import java.util.List;

@Getter @Setter               // Génère tous les getters/setters
@NoArgsConstructor            // Génère le constructeur vide
@AllArgsConstructor           // Génère un constructeur complet
@Builder                      // Permet Utilisateur.builder()...
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class Utilisateur {

    @Id
    @GeneratedValue
    private UUID id;

    private String nom;
    private String prenom;
    private String username;
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    private Boolean actif = true;

    @OneToMany(mappedBy = "utilisateur", cascade = CascadeType.ALL)
    private List<LogAction> logActions;

}
