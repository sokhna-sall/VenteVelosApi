package sn.edu.ept.milia.VenteVelosApi.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;

@Entity
@Table(name = "article_commande")
@Getter
@Setter
@NoArgsConstructor

public class ArticleCommande {
    @EmbeddedId
    private ArticleCommandeId id;

    @MapsId("numeroCommande")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "NUMERO_COMMANDE")
    private Commande commande;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "PRODUIT_ID")
    private Produit produit;

    @Column(name = "QUANTITE", nullable = false)
    private Integer quantite;

    @Column(name = "PRIX_DEPART", nullable = false, precision = 10, scale = 2)
    private BigDecimal prixDepart;

    @Column(name = "REMISE", nullable = false, precision = 10, scale = 2)
    private BigDecimal remise = BigDecimal.ZERO;
}
