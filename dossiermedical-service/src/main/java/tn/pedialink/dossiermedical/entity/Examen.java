package tn.pedialink.dossiermedical.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "examens")
public class Examen {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "patient_id", nullable = false)
    private String patientId;
    
    @Column(name = "medecin_id")
    private String medecinId;
    
    @Column(name = "consultation_id")
    private String consultationId;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "type_examen")
    private TypeExamen typeExamen;
    
    @Column(name = "nom_examen")
    private String nomExamen;
    
    @Column(name = "date_examen")
    private LocalDateTime dateExamen;
    
    @Column(name = "resultats", columnDefinition = "TEXT")
    private String resultats;
    
    @Column(name = "interpretation", columnDefinition = "TEXT")
    private String interpretation;
    
    @Column(name = "laboratoire")
    private String laboratoire;
    
    @Column(name = "fichier_url")
    private String fichierUrl;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
