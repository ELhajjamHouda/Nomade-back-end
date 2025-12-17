package tch.sme2d.nomde.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tch.sme2d.nomde.entities.Employe;

import java.util.List;
import java.util.UUID;

public interface EmployeRepository extends JpaRepository<Employe, UUID> {

    List<Employe> findByChantierId(UUID chantierId);

}
