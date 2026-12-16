package sn.edu.ept.milia.VenteVelosApi.dto;

import sn.edu.ept.milia.VenteVelosApi.entities.Produit;

import java.math.BigDecimal;

public record ProduitSimple(
        Integer id,
        String nom,
        Integer marqueId,
        Integer categorieId,
        Short anneeModel,
        BigDecimal prixDepart
) {
    public static ProduitSimple from(Produit produit) {
        return new ProduitSimple(
                produit.getId(),
                produit.getNom(),
                produit.getMarque() == null ? null : produit.getMarque().getId(),
                produit.getCategorie() == null ? null : produit.getCategorie().getId(),
                produit.getAnneeModel(),
                produit.getPrixDepart()
        );
    }
}
