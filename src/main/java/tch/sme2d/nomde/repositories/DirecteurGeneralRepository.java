package tch.sme2d.nomde.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tch.sme2d.nomde.entities.DirecteurGeneral;

import java.util.UUID;

public interface DirecteurGeneralRepository extends JpaRepository<DirecteurGeneral, UUID> {
}
