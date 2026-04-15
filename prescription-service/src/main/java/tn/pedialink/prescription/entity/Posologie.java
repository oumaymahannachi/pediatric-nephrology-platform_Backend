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
@Table(name = "posologies")
public class Posologie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medicament_id", nullable = false)
    private Medicament medicament;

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

    @Column(name = "is_pediatrique")
    private Boolean isPediatrique;

    @Column(name = "poids_patient_kg")
    private Double poidsPatientKg;

    @Column(name = "dose_par_kg")
    private Double doseParKg;

    @Column(name = "surface_corporelle_m2")
    private Double surfaceCorporelleM2;

    @Column(name = "dose_totale_calculee")
    private Double doseTotaleCalculee;

    @Column(name = "calcul_dose_details", columnDefinition = "TEXT")
    private String calculDoseDetails;

    @Column(name = "ajustement_renal")
    private Boolean ajustementRenal;

    @Column(name = "ajustement_hepatique")
    private Boolean ajustementHepatique;

    @Column(name = "justification_ajustement", columnDefinition = "TEXT")
    private String justificationAjustement;
}
