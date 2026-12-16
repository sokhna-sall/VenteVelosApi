package sn.edu.ept.milia.VenteVelosApi.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.edu.ept.milia.VenteVelosApi.dto.ProduitSimple;
import sn.edu.ept.milia.VenteVelosApi.repositories.ProduitRepository;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProduitService {
    private final ProduitRepository produitRepository;

    public List<ProduitSimple> getAllProduits() {
        return produitRepository.findAll().stream()
                .map(ProduitSimple::from)
                .toList();
    }
}
