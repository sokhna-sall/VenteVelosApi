package sn.edu.ept.milia.VenteVelosApi.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.edu.ept.milia.VenteVelosApi.dto.StockMagasin;
import sn.edu.ept.milia.VenteVelosApi.dto.StockProduit;
import sn.edu.ept.milia.VenteVelosApi.entities.Stock;
import sn.edu.ept.milia.VenteVelosApi.repositories.StockRepository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@Service
public class StockService {
    private final StockRepository stockRepository;

    @Transactional(readOnly = true)
    public List<StockProduit> getStockRestantParProduit() {
        Map<Integer, StockProduitData> stocks = new LinkedHashMap<>();

        for (Stock stock : stockRepository.findAll()) {
            Integer produitId = stock.getProduit().getId();
            StockProduitData produit = stocks.computeIfAbsent(
                    produitId,
                    id -> new StockProduitData(stock.getProduit().getNom())
            );
            produit.quantiteTotale += stock.getQuantite();
            produit.stocksParMagasin.add(new StockMagasin(
                    stock.getMagasin().getId(),
                    stock.getMagasin().getNom(),
                    stock.getQuantite()
            ));
        }

        return stocks.entrySet().stream()
                .map(entry -> new StockProduit(
                        entry.getKey(),
                        entry.getValue().nom,
                        entry.getValue().quantiteTotale,
                        entry.getValue().stocksParMagasin
                ))
                .toList();
    }

    private static class StockProduitData {
        private final String nom;
        private int quantiteTotale;
        private final List<StockMagasin> stocksParMagasin = new ArrayList<>();

        private StockProduitData(String nom) {
            this.nom = nom;
        }
    }
}
