package tn.pedialink.dossiermedical.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class ParametresTechniques {
    @Column(name = "duree_seance")
    private Double dureeSeance;
    
    @Column(name = "debit_sanguin")
    private Double debitSanguin;
    
    @Column(name = "debit_dialysat")
    private Double debitDialysat;
    
    @Column(name = "ultrafiltration")
    private Double ultrafiltration;
    
    @Column(name = "anticoagulation")
    private String anticoagulation;
}
