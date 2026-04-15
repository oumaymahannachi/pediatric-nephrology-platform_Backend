package tn.pedialink.dossiermedical.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "dialyses")
public class Dialyse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "patient_id", nullable = false)
    private String patientId;
    
    @Column(name = "medecin_id")
    private String medecinId;
    
    @Column(name = "consultation_id")
    private String consultationId;
    
    @Column(name = "date_seance")
    private LocalDateTime dateSeance;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "type_dialyse")
    private TypeDialyse typeDialyse;
    
    @Embedded
    private ParametresTechniques parametres;
    
    @Column(name = "acces_vasculaire")
    private String accesVasculaire;
    
    @Column(name = "complications", columnDefinition = "TEXT")
    private String complications;
    
    @Column(name = "observations", columnDefinition = "TEXT")
    private String observations;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "statut")
    private StatutDialyse statut;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
