package sn.edu.ept.milia.VenteVelosApi.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "commande")
@Getter
@Setter
@NoArgsConstructor

public class Commande {
    @Id

    @Column(name = "NUMERO")
    private Integer numero;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CLIENT_ID")
    private Client client;

    @Column(name = "STATUT", nullable = false)
    private Byte statut;

    @Column(name = "DATE_COMMANDE", nullable = false)
    private LocalDate dateCommande;

    @Column(name = "DATE_LIVRAISON_VOULUE", nullable = false)
    private LocalDate dateLivraisonVoulue;

    @Column(name = "DATE_LIVRAISON")
    private LocalDate dateLivraison;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "MAGASIN_ID")
    private Magasin magasin;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "VENDEUR_ID")
    private Employe vendeur;
}
