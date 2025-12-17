package tch.sme2d.nomde.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tch.sme2d.nomde.entities.Rapport;

import java.util.UUID;
import java.util.List;

public interface RapportRepository extends JpaRepository<Rapport, UUID> {

    List<Rapport> findByChantierId(UUID chantierId);

    List<Rapport> findByDirecteurGeneralId(UUID directeurId);
}
