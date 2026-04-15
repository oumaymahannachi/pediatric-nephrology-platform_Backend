package tn.pedialink.prescription.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "medicaments")
public class Medicament {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prescription_id", nullable = false)
    private Prescription prescription;

    @Column(name = "nom_commercial", nullable = false)
    private String nomCommercial;

    @Column(name = "dci")
    private String dci;

    @Column(name = "forme_pharmaceutique")
    private String formePharmaceutique;

    @Column(name = "dosage")
    private String dosage;

    @OneToOne(mappedBy = "medicament", cascade = CascadeType.ALL, orphanRemoval = true)
    private Posologie posologie;

    @Column(name = "instructions_speciales", columnDefinition = "TEXT")
    private String instructionsSpeciales;

    @Column(name = "substitutable")
    private Boolean substitutable;

    @ElementCollection
    @CollectionTable(name = "medicament_contre_indications", joinColumns = @JoinColumn(name = "medicament_id"))
    @Column(name = "contre_indication")
    @Builder.Default
    private List<String> contreIndications = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "medicament_interactions", joinColumns = @JoinColumn(name = "medicament_id"))
    @Column(name = "interaction")
    @Builder.Default
    private List<String> interactionsConnues = new ArrayList<>();
}
