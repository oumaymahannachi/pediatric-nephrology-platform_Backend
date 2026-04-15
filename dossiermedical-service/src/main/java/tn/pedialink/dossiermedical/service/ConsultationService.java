package tn.pedialink.dossiermedical.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tn.pedialink.dossiermedical.dto.ConsultationDto;
import tn.pedialink.dossiermedical.entity.Consultation;
import tn.pedialink.dossiermedical.entity.StatutConsultation;
import tn.pedialink.dossiermedical.repository.ConsultationRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ConsultationService {

    private final ConsultationRepository consultationRepository;

    public Consultation createConsultation(ConsultationDto dto) {
        Consultation consultation = new Consultation();
        consultation.setPatientId(dto.getPatientId());
        consultation.setMedecinId(dto.getMedecinId());
        consultation.setDateRendezVous(dto.getDateRendezVous());
        consultation.setMotifConsultation(dto.getMotifConsultation());
        consultation.setObservationsCliniques(dto.getObservationsCliniques());
        consultation.setDiagnostic(dto.getDiagnostic());
        consultation.setRecommandations(dto.getRecommandations());
        consultation.setCompteRendu(dto.getCompteRendu());
        consultation.setStatut(dto.getStatut() != null ? dto.getStatut() : StatutConsultation.PLANIFIEE);
        return consultationRepository.save(consultation);
    }

    public Consultation updateConsultation(Long id, ConsultationDto dto) {
        Consultation consultation = getConsultationById(id);
        consultation.setDateRendezVous(dto.getDateRendezVous());
        consultation.setMotifConsultation(dto.getMotifConsultation());
        consultation.setObservationsCliniques(dto.getObservationsCliniques());
        consultation.setDiagnostic(dto.getDiagnostic());
        consultation.setRecommandations(dto.getRecommandations());
        consultation.setCompteRendu(dto.getCompteRendu());
        if (dto.getStatut() != null) consultation.setStatut(dto.getStatut());
        return consultationRepository.save(consultation);
    }

    public Consultation getConsultationById(Long id) {
        return consultationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Consultation non trouvée: " + id));
    }

    public List<Consultation> getConsultationsByPatient(String patientId) {
        return consultationRepository.findByPatientIdOrderByDateRendezVousDesc(patientId);
    }

    public Page<Consultation> getConsultationsByPatientPaged(String patientId, StatutConsultation statut, Pageable pageable) {
        if (statut != null) {
            return consultationRepository.search(null, patientId, statut, pageable);
        }
        return consultationRepository.findByPatientId(patientId, pageable);
    }

    public Page<Consultation> getConsultationsByMedecinPaged(String medecinId, Pageable pageable) {
        return consultationRepository.findByMedecinId(medecinId, pageable);
    }

    public Page<Consultation> search(String keyword, String patientId, StatutConsultation statut, Pageable pageable) {
        return consultationRepository.search(keyword, patientId, statut, pageable);
    }

    public Page<Consultation> getAllPaged(Pageable pageable) {
        return consultationRepository.findAll(pageable);
    }

    public List<Consultation> getAllConsultations() {
        return consultationRepository.findAll();
    }

    public void deleteConsultation(Long id) {
        getConsultationById(id);
        consultationRepository.deleteById(id);
    }
}
