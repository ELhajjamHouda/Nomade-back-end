package tch.sme2d.nomde.entities;

import jakarta.persistence.*;
import java.util.List;
import java.util.UUID;

@Entity
public class Chantier {

    @Id
    @GeneratedValue
    private UUID id;

    private String nom;
    private String localisation;
    private Boolean actif = true;

    @ManyToOne
    private ChefChantier chefChantier;

    @OneToMany(mappedBy = "chantier", cascade = CascadeType.ALL)
    private List<Employe> employes;

    @OneToMany(mappedBy = "chantier", cascade = CascadeType.ALL)
    private List<Presence> presences;

    @OneToMany(mappedBy = "chantier", cascade = CascadeType.ALL)
    private List<Rapport> rapports;

    // getters and setters
}
