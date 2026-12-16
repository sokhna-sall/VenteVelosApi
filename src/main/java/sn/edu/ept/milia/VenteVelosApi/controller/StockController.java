package sn.edu.ept.milia.VenteVelosApi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.edu.ept.milia.VenteVelosApi.dto.StockProduit;
import sn.edu.ept.milia.VenteVelosApi.services.StockService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/stocks")
public class StockController {
    private final StockService stockService;

    @GetMapping
    public List<StockProduit> getStockRestantParProduit() {
        return stockService.getStockRestantParProduit();
    }
}
