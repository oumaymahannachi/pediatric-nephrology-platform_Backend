package tn.pedialink.dossiermedical.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "consultations")
public class Consultation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "patient_id", nullable = false)
    private String patientId;
    
    @Column(name = "medecin_id", nullable = false)
    private String medecinId;
    
    @Column(name = "date_rendez_vous")
    private LocalDateTime dateRendezVous;
    
    @Column(name = "motif_consultation", columnDefinition = "TEXT")
    private String motifConsultation;
    
    @Column(name = "observations_cliniques", columnDefinition = "TEXT")
    private String observationsCliniques;
    
    @Column(name = "diagnostic", columnDefinition = "TEXT")
    private String diagnostic;
    
    @Column(name = "recommandations", columnDefinition = "TEXT")
    private String recommandations;
    
    @Column(name = "compte_rendu", columnDefinition = "TEXT")
    private String compteRendu;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "statut")
    private StatutConsultation statut;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
