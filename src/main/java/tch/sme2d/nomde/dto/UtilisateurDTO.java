package tch.sme2d.nomde.dto;

import java.util.UUID;

public class UtilisateurDTO {
    private UUID id;
    private String nom;
    private String prenom;
    private String username;
    private String role; // DIRECTEUR_GENERAL / CHEF_CHANTIER / EMPLOYE
    private Boolean actif;
}
