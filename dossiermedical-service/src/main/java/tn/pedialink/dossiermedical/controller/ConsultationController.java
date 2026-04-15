package tn.pedialink.dossiermedical.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.pedialink.dossiermedical.dto.ApiResponse;
import tn.pedialink.dossiermedical.dto.ConsultationDto;
import tn.pedialink.dossiermedical.entity.Consultation;
import tn.pedialink.dossiermedical.entity.StatutConsultation;
import tn.pedialink.dossiermedical.service.ConsultationService;

import java.util.List;

@RestController
@RequestMapping("/api/consultations")
@RequiredArgsConstructor
public class ConsultationController {

    private final ConsultationService consultationService;

    @PostMapping
    public ResponseEntity<ApiResponse> createConsultation(@Valid @RequestBody ConsultationDto dto) {
        Consultation consultation = consultationService.createConsultation(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(new ApiResponse(true, "Consultation creee avec succes", consultation));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateConsultation(@PathVariable Long id, @Valid @RequestBody ConsultationDto dto) {
        Consultation consultation = consultationService.updateConsultation(id, dto);
        return ResponseEntity.ok(new ApiResponse(true, "Consultation mise a jour", consultation));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getConsultationById(@PathVariable Long id) {
        Consultation consultation = consultationService.getConsultationById(id);
        return ResponseEntity.ok(new ApiResponse(true, "Consultation trouvee", consultation));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<ApiResponse> getConsultationsByPatient(
            @PathVariable String patientId,
            @RequestParam(required = false) StatutConsultation statut,
            @RequestParam(defaultValue = "dateRendezVous") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Consultation> result = consultationService.getConsultationsByPatientPaged(patientId, statut, pageable);
        return ResponseEntity.ok(new ApiResponse(true, "Consultations du patient", result));
    }

    @GetMapping("/medecin/{medecinId}")
    public ResponseEntity<ApiResponse> getConsultationsByMedecin(
            @PathVariable String medecinId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("dateRendezVous").descending());
        Page<Consultation> result = consultationService.getConsultationsByMedecinPaged(medecinId, pageable);
        return ResponseEntity.ok(new ApiResponse(true, "Consultations du medecin", result));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String patientId,
            @RequestParam(required = false) StatutConsultation statut,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "dateRendezVous") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Consultation> result = consultationService.search(keyword, patientId, statut, pageable);
        return ResponseEntity.ok(new ApiResponse(true, "Resultats de recherche", result));
    }

    @GetMapping
    public ResponseEntity<ApiResponse> getAllConsultations(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Consultation> result = consultationService.getAllPaged(pageable);
        return ResponseEntity.ok(new ApiResponse(true, "Liste des consultations", result));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteConsultation(@PathVariable Long id) {
        consultationService.deleteConsultation(id);
        return ResponseEntity.ok(new ApiResponse(true, "Consultation supprimee", null));
    }
}
