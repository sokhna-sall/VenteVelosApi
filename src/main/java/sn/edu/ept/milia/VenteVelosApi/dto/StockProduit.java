package sn.edu.ept.milia.VenteVelosApi.dto;

import java.util.List;

public record StockProduit(
        Integer produitId,
        String produitNom,
        Integer quantiteTotale,
        List<StockMagasin> stocksParMagasin
) {
}
