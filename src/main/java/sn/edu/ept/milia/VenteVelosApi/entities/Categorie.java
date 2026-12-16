package sn.edu.ept.milia.VenteVelosApi.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "categorie", catalog = "production")
@Getter
@Setter
@NoArgsConstructor

public class Categorie {
    @Id
    @Column(name = "ID")
    private Integer id;

    @Column(name = "NOM", nullable = false)
    private String nom;
}
