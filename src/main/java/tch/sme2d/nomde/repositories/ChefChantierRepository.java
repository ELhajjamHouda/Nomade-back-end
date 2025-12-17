package tch.sme2d.nomde.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tch.sme2d.nomde.entities.ChefChantier;

import java.util.UUID;

public interface ChefChantierRepository extends JpaRepository<ChefChantier, UUID> {
}

