package tch.sme2d.nomde.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tch.sme2d.nomde.entities.Presence;

import java.util.UUID;
import java.time.LocalDate;
import java.util.List;

public interface PresenceRepository extends JpaRepository<Presence, UUID> {

    List<Presence> findByEmployeId(UUID employeId);

    List<Presence> findByChantierIdAndDate(UUID chantierId, LocalDate date);
}

