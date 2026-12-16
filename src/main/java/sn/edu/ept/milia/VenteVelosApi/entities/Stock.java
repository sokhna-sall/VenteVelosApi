package sn.edu.ept.milia.VenteVelosApi.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "stock", catalog = "production")
@Getter
@Setter
@NoArgsConstructor

public class Stock {
    @EmbeddedId
    private StockId id;
    @MapsId("magasinId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MAGASIN_ID")
    private Magasin magasin;
    @MapsId("produitId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PRODUIT_ID")
    private Produit produit;
    @Column(name = "QUANTITE", nullable = false)
    private Integer quantite = 0;
}
