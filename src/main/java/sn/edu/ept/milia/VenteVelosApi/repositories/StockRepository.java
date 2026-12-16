package sn.edu.ept.milia.VenteVelosApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.ept.milia.VenteVelosApi.entities.Stock;
import sn.edu.ept.milia.VenteVelosApi.entities.StockId;

public interface StockRepository extends JpaRepository<Stock, StockId> {
}
