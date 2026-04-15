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
@Table(name = "observances")
public class Observance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "traitement_chronique_id", nullable = false)
    private TraitementChronique traitementChronique;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @Column(name = "pris")
    private Boolean pris;

    @Column(name = "heure_prise")
    private Integer heurePrise;

    @Column(name = "commentaire", columnDefinition = "TEXT")
    private String commentaire;

    @Column(name = "quantite_prise")
    private Double quantitePrise;

    @Column(name = "oublie")
    private Boolean oublie;

    @Column(name = "pris_hors_horaire")
    private Boolean prisHorsHoraire;
}
