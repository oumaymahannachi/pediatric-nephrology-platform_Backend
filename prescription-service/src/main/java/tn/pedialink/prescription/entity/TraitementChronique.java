package tn.pedialink.prescription.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "traitements_chroniques", indexes = {
        @Index(name = "idx_patient_actif", columnList = "patient_id, actif"),
        @Index(name = "idx_renouvellement", columnList = "date_prochain_renouvellement")
})
public class TraitementChronique {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "patient_id", nullable = false)
    private String patientId;

    @Column(name = "medecin_prescripteur_id", nullable = false)
    private String medecinPrescripteurId;

    @Column(name = "nom_traitement", nullable = false)
    private String nomTraitement;

    @Column(name = "pathologie")
    private String pathologie;

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "date_fin_prevue")
    private LocalDate dateFinPrevue;

    @Column(name = "date_fin_effective")
    private LocalDate dateFinEffective;

    @Column(name = "actif", nullable = false)
    private Boolean actif;

    @OneToMany(mappedBy = "traitementChronique", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<MedicamentChronique> medicaments = new ArrayList<>();

    @Column(name = "duree_entre_renouvellements_jours")
    private Integer dureeEntreRenouvellementsJours;

    @Column(name = "date_dernier_renouvellement")
    private LocalDate dateDernierRenouvellement;

    @Column(name = "date_prochain_renouvellement")
    private LocalDate dateProchainRenouvellement;

    @OneToMany(mappedBy = "traitementChronique", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Renouvellement> historiqueRenouvellements = new ArrayList<>();

    @OneToMany(mappedBy = "traitementChronique", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Bilan> bilansProgrammes = new ArrayList<>();

    @OneToMany(mappedBy = "traitementChronique", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Observance> historiqueObservance = new ArrayList<>();

    @Column(name = "notes_evolution", columnDefinition = "TEXT")
    private String notesEvolution;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
