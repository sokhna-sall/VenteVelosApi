package sn.edu.ept.milia.VenteVelosApi.entities;

import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
public abstract class Personne {

    private String prenom;
    private String nom;
    private String email;
    private String telephone;
}