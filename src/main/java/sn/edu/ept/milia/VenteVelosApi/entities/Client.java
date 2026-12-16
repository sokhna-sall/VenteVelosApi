package sn.edu.ept.milia.VenteVelosApi.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "client")
public class Client extends Personne {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String adresse;
    private String ville;
    private String etat;

    @Column(name = "CODE_ZIP")
    private String codeZip;
}