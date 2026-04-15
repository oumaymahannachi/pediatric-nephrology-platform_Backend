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
@Table(name = "prescriptions", indexes = {
        @Index(name = "idx_patient_date", columnList = "patient_id, date_prescription"),
        @Index(name = "idx_medecin_statut", columnList = "medecin_id, statut")
})
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "patient_id", nullable = false)
    private String patientId;

    @Column(name = "medecin_id", nullable = false)
    private String medecinId;

    @Column(name = "date_prescription", nullable = false)
    private LocalDate datePrescription;

    @Column(name = "date_expiration")
    private LocalDate dateExpiration;

    @Column(name = "duree_validite_jours")
    private Integer dureeValiditeJours;

    @Column(name = "diagnostic", columnDefinition = "TEXT")
    private String diagnostic;

    @OneToMany(mappedBy = "prescription", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<Medicament> medicaments = new ArrayList<>();

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut", nullable = false)
    private StatutPrescription statut;

    @Column(name = "renouvelable")
    private Boolean renouvelable;

    @Column(name = "nombre_renouvellements_restants")
    private Integer nombreRenouvellementsRestants;

    @Column(name = "nombre_renouvellements_effectues")
    private Integer nombreRenouvellementsEffectues;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public enum StatutPrescription {
        ACTIVE, EXPIREE, TERMINEE, ANNULEE, RENOUVELEE
    }
}
