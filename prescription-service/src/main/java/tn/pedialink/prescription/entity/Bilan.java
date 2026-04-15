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
@Table(name = "bilans")
public class Bilan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "traitement_chronique_id", nullable = false)
    private TraitementChronique traitementChronique;

    @Column(name = "type_bilan", nullable = false)
    private String typeBilan;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "date_prevue", nullable = false)
    private LocalDate datePrevue;

    @Column(name = "date_realisation")
    private LocalDate dateRealisation;

    @Column(name = "resultat", columnDefinition = "TEXT")
    private String resultat;

    @Column(name = "realise")
    private Boolean realise;

    @Column(name = "alerte_si_anomalie", columnDefinition = "TEXT")
    private String alerteSiAnomalie;
}
