package tch.sme2d.nomde.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tch.sme2d.nomde.entities.Utilisateur;

import java.util.Optional;
import java.util.UUID;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, UUID> {

    // Exemple : login check
    Optional<Utilisateur> findByUsername(String username);
}