package tch.sme2d.nomde.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tch.sme2d.nomde.entities.LogAction;

import java.util.UUID;
import java.util.List;

public interface LogActionRepository extends JpaRepository<LogAction, UUID> {

    List<LogAction> findByUtilisateurActionId(UUID userId);
}
