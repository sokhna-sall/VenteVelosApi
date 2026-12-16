package sn.edu.ept.milia.VenteVelosApi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.edu.ept.milia.VenteVelosApi.dto.ProduitSimple;
import sn.edu.ept.milia.VenteVelosApi.services.ProduitService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/produits")
public class ProduitController {
    private final ProduitService produitService;

    @GetMapping
    public List<ProduitSimple> getAll() {
        return produitService.getAllProduits();
    }
}
