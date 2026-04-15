package tn.pedialink.prescription.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "medicaments_chroniques")
public class MedicamentChronique {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "traitement_chronique_id", nullable = false)
    private TraitementChronique traitementChronique;

    @Column(name = "nom_commercial", nullable = false)
    private String nomCommercial;

    @Column(name = "dci")
    private String dci;

    @Column(name = "dosage")
    private String dosage;

    @Column(name = "quantite")
    private Double quantite;

    @Column(name = "unite")
    private String unite;

    @Column(name = "frequence")
    private String frequence;

    @Column(name = "moment_prise")
    private String momentPrise;

    @Column(name = "duree_traitement_jours")
    private Integer dureeTraitementJours;

    @Column(name = "medicament_principal")
    private Boolean medicamentPrincipal;
}
