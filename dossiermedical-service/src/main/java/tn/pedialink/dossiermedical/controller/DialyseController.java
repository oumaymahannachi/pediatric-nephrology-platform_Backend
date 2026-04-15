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
import tn.pedialink.dossiermedical.dto.DialyseDto;
import tn.pedialink.dossiermedical.entity.Dialyse;
import tn.pedialink.dossiermedical.entity.StatutDialyse;
import tn.pedialink.dossiermedical.service.DialyseService;

@RestController
@RequestMapping("/api/dialyses")
@RequiredArgsConstructor
public class DialyseController {

    private final DialyseService dialyseService;

    @PostMapping
    public ResponseEntity<ApiResponse> createDialyse(@Valid @RequestBody DialyseDto dto) {
        Dialyse dialyse = dialyseService.createDialyse(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(new ApiResponse(true, "Seance de dialyse creee avec succes", dialyse));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateDialyse(@PathVariable Long id, @Valid @RequestBody DialyseDto dto) {
        Dialyse dialyse = dialyseService.updateDialyse(id, dto);
        return ResponseEntity.ok(new ApiResponse(true, "Seance de dialyse mise a jour", dialyse));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getDialyseById(@PathVariable Long id) {
        Dialyse dialyse = dialyseService.getDialyseById(id);
        return ResponseEntity.ok(new ApiResponse(true, "Seance de dialyse trouvee", dialyse));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<ApiResponse> getDialysesByPatient(
            @PathVariable String patientId,
            @RequestParam(required = false) StatutDialyse statut,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "dateSeance") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Dialyse> result = dialyseService.getDialysesByPatientPaged(patientId, statut, pageable);
        return ResponseEntity.ok(new ApiResponse(true, "Seances de dialyse du patient", result));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String patientId,
            @RequestParam(required = false) StatutDialyse statut,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "dateSeance") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Dialyse> result = dialyseService.search(keyword, patientId, statut, pageable);
        return ResponseEntity.ok(new ApiResponse(true, "Resultats de recherche", result));
    }

    @GetMapping
    public ResponseEntity<ApiResponse> getAllDialyses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return ResponseEntity.ok(new ApiResponse(true, "Liste des seances de dialyse", dialyseService.getAllPaged(pageable)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteDialyse(@PathVariable Long id) {
        dialyseService.deleteDialyse(id);
        return ResponseEntity.ok(new ApiResponse(true, "Seance de dialyse supprimee", null));
    }
}
