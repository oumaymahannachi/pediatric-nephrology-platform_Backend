package tn.pedialink.dossiermedical.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tn.pedialink.dossiermedical.dto.ExamenDto;
import tn.pedialink.dossiermedical.entity.Examen;
import tn.pedialink.dossiermedical.entity.TypeExamen;
import tn.pedialink.dossiermedical.repository.ExamenRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExamenService {

    private final ExamenRepository examenRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public Examen createExamen(ExamenDto dto) {
        Examen examen = new Examen();
        examen.setPatientId(dto.getPatientId());
        examen.setMedecinId(dto.getMedecinId());
        examen.setConsultationId(dto.getConsultationId());
        examen.setTypeExamen(dto.getTypeExamen());
        examen.setNomExamen(dto.getNomExamen());
        examen.setDateExamen(dto.getDateExamen());
        examen.setResultats(convertToJson(dto.getResultats()));
        examen.setInterpretation(dto.getInterpretation());
        examen.setLaboratoire(dto.getLaboratoire());
        examen.setFichierUrl(dto.getFichierUrl());
        return examenRepository.save(examen);
    }

    public Examen updateExamen(Long id, ExamenDto dto) {
        Examen examen = getExamenById(id);
        examen.setTypeExamen(dto.getTypeExamen());
        examen.setNomExamen(dto.getNomExamen());
        examen.setDateExamen(dto.getDateExamen());
        examen.setResultats(convertToJson(dto.getResultats()));
        examen.setInterpretation(dto.getInterpretation());
        examen.setLaboratoire(dto.getLaboratoire());
        examen.setFichierUrl(dto.getFichierUrl());
        return examenRepository.save(examen);
    }

    public Examen getExamenById(Long id) {
        return examenRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Examen non trouvé: " + id));
    }

    public List<Examen> getExamensByPatient(String patientId) {
        return examenRepository.findByPatientIdOrderByDateExamenDesc(patientId);
    }

    public Page<Examen> getExamensByPatientPaged(String patientId, TypeExamen typeExamen, Pageable pageable) {
        if (typeExamen != null) {
            return examenRepository.search(null, patientId, typeExamen, pageable);
        }
        return examenRepository.findByPatientId(patientId, pageable);
    }

    public Page<Examen> search(String keyword, String patientId, TypeExamen typeExamen, Pageable pageable) {
        return examenRepository.search(keyword, patientId, typeExamen, pageable);
    }

    public Page<Examen> getAllPaged(Pageable pageable) {
        return examenRepository.findAll(pageable);
    }

    public void deleteExamen(Long id) {
        getExamenById(id);
        examenRepository.deleteById(id);
    }

    private String convertToJson(Object obj) {
        if (obj == null) return null;
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Erreur de conversion JSON", e);
        }
    }
}
