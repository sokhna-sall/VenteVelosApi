package sn.edu.ept.milia.VenteVelosApi.dto;

import sn.edu.ept.milia.VenteVelosApi.entities.Employe;

public record EmployeSimple(
        Integer id,
        String prenom,
        String nom,
        String email,
        String telephone,
        Boolean actif
) {
    public static EmployeSimple from(Employe e) {
        return new EmployeSimple(
                e.getId(),
                e.getPrenom(),
                e.getNom(),
                e.getEmail(),
                e.getTelephone(),
                e.getActif()
        );
    }
}