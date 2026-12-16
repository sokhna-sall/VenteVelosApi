package sn.edu.ept.milia.VenteVelosApi.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "marque", catalog = "production")
@Getter
@Setter
@NoArgsConstructor

public class Marque {
    @Id
    @Column(name = "ID")
    private Integer id;

    @Column(name = "NOM", nullable = false)
    private String nom;
}
