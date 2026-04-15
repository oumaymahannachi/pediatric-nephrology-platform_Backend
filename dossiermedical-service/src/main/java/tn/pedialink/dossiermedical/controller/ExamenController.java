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
import tn.pedialink.dossiermedical.dto.ExamenDto;
import tn.pedialink.dossiermedical.entity.Examen;
import tn.pedialink.dossiermedical.entity.TypeExamen;
import tn.pedialink.dossiermedical.service.ExamenService;

@RestController
@RequestMapping("/api/examens")
@RequiredArgsConstructor
public class ExamenController {

    private final ExamenService examenService;

    @PostMapping
    public ResponseEntity<ApiResponse> createExamen(@Valid @RequestBody ExamenDto dto) {
        Examen examen = examenService.createExamen(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(new ApiResponse(true, "Examen cree avec succes", examen));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateExamen(@PathVariable Long id, @Valid @RequestBody ExamenDto dto) {
        Examen examen = examenService.updateExamen(id, dto);
        return ResponseEntity.ok(new ApiResponse(true, "Examen mis a jour", examen));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getExamenById(@PathVariable Long id) {
        Examen examen = examenService.getExamenById(id);
        return ResponseEntity.ok(new ApiResponse(true, "Examen trouve", examen));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<ApiResponse> getExamensByPatient(
            @PathVariable String patientId,
            @RequestParam(required = false) TypeExamen typeExamen,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "dateExamen") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Examen> result = examenService.getExamensByPatientPaged(patientId, typeExamen, pageable);
        return ResponseEntity.ok(new ApiResponse(true, "Examens du patient", result));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String patientId,
            @RequestParam(required = false) TypeExamen typeExamen,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "dateExamen") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Examen> result = examenService.search(keyword, patientId, typeExamen, pageable);
        return ResponseEntity.ok(new ApiResponse(true, "Resultats de recherche", result));
    }

    @GetMapping
    public ResponseEntity<ApiResponse> getAllExamens(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return ResponseEntity.ok(new ApiResponse(true, "Liste des examens", examenService.getAllPaged(pageable)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteExamen(@PathVariable Long id) {
        examenService.deleteExamen(id);
        return ResponseEntity.ok(new ApiResponse(true, "Examen supprime", null));
    }
}
