package tn.pedialink.prescription.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "renouvellements")
public class Renouvellement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "traitement_chronique_id", nullable = false)
    private TraitementChronique traitementChronique;

    @Column(name = "date_renouvellement", nullable = false)
    private LocalDate dateRenouvellement;

    @Column(name = "prescription_id")
    private String prescriptionId;

    @Column(name = "medecin_id")
    private String medecinId;

    @Column(name = "nombre_unites_delivrees")
    private Integer nombreUnitesDelivrees;

    @Column(name = "pharmacien_id")
    private String pharmacienId;

    @Column(name = "avec_consultation")
    private Boolean avecConsultation;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
