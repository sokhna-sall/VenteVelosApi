package sn.edu.ept.milia.VenteVelosApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.ept.milia.VenteVelosApi.entities.Produit;

public interface ProduitRepository extends JpaRepository<Produit, Integer> {
}
