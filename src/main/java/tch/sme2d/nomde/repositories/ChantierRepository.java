package tch.sme2d.nomde.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tch.sme2d.nomde.entities.Chantier;

import java.util.List;
import java.util.UUID;

public interface ChantierRepository extends JpaRepository<Chantier, UUID> {

    // récupérer les chantiers d’un chef
    List<Chantier> findByChefChantierId(UUID chefId);
}

