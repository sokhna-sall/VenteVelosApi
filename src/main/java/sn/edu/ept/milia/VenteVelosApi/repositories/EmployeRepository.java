package sn.edu.ept.milia.VenteVelosApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.ept.milia.VenteVelosApi.entities.Employe;

public interface EmployeRepository extends JpaRepository<Employe, Integer> {
}