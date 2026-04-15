package tn.pedialink.dossiermedical.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tn.pedialink.dossiermedical.dto.DialyseDto;
import tn.pedialink.dossiermedical.entity.Dialyse;
import tn.pedialink.dossiermedical.entity.StatutDialyse;
import tn.pedialink.dossiermedical.repository.DialyseRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DialyseService {

    private final DialyseRepository dialyseRepository;

    public Dialyse createDialyse(DialyseDto dto) {
        Dialyse dialyse = new Dialyse();
        dialyse.setPatientId(dto.getPatientId());
        dialyse.setMedecinId(dto.getMedecinId());
        dialyse.setConsultationId(dto.getConsultationId());
        dialyse.setDateSeance(dto.getDateSeance());
        dialyse.setTypeDialyse(dto.getTypeDialyse());
        dialyse.setParametres(dto.getParametres());
        dialyse.setAccesVasculaire(dto.getAccesVasculaire());
        dialyse.setComplications(dto.getComplications());
        dialyse.setObservations(dto.getObservations());
        dialyse.setStatut(dto.getStatut() != null ? dto.getStatut() : StatutDialyse.PLANIFIEE);
        return dialyseRepository.save(dialyse);
    }

    public Dialyse updateDialyse(Long id, DialyseDto dto) {
        Dialyse dialyse = getDialyseById(id);
        dialyse.setDateSeance(dto.getDateSeance());
        dialyse.setTypeDialyse(dto.getTypeDialyse());
        dialyse.setParametres(dto.getParametres());
        dialyse.setAccesVasculaire(dto.getAccesVasculaire());
        dialyse.setComplications(dto.getComplications());
        dialyse.setObservations(dto.getObservations());
        if (dto.getStatut() != null) dialyse.setStatut(dto.getStatut());
        return dialyseRepository.save(dialyse);
    }

    public Dialyse getDialyseById(Long id) {
        return dialyseRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Dialyse non trouvée: " + id));
    }

    public List<Dialyse> getDialysesByPatient(String patientId) {
        return dialyseRepository.findByPatientIdOrderByDateSeanceDesc(patientId);
    }

    public Page<Dialyse> getDialysesByPatientPaged(String patientId, StatutDialyse statut, Pageable pageable) {
        if (statut != null) {
            return dialyseRepository.search(null, patientId, statut, pageable);
        }
        return dialyseRepository.findByPatientId(patientId, pageable);
    }

    public Page<Dialyse> search(String keyword, String patientId, StatutDialyse statut, Pageable pageable) {
        return dialyseRepository.search(keyword, patientId, statut, pageable);
    }

    public Page<Dialyse> getAllPaged(Pageable pageable) {
        return dialyseRepository.findAll(pageable);
    }

    public void deleteDialyse(Long id) {
        getDialyseById(id);
        dialyseRepository.deleteById(id);
    }
}
