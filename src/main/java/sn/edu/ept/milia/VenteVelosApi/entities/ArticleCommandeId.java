package sn.edu.ept.milia.VenteVelosApi.entities;

import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode

public class ArticleCommandeId implements Serializable {
    private Integer numeroCommande;
    private Integer ligne;
}
