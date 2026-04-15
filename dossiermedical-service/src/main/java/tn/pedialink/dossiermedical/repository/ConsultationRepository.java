package tn.pedialink.dossiermedical.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.pedialink.dossiermedical.entity.Consultation;
import tn.pedialink.dossiermedical.entity.StatutConsultation;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ConsultationRepository extends JpaRepository<Consultation, Long> {

    List<Consultation> findByPatientId(String patientId);
    List<Consultation> findByMedecinId(String medecinId);

    // Tri
    List<Consultation> findByPatientIdOrderByDateRendezVousDesc(String patientId);
    List<Consultation> findByMedecinIdOrderByDateRendezVousDesc(String medecinId);

    // Filtre par statut
    List<Consultation> findByStatut(StatutConsultation statut);
    List<Consultation> findByPatientIdAndStatut(String patientId, StatutConsultation statut);

    // Pagination
    Page<Consultation> findByPatientId(String patientId, Pageable pageable);
    Page<Consultation> findByMedecinId(String medecinId, Pageable pageable);

    // Recherche par mot-clé dans diagnostic ou motif
    @Query("SELECT c FROM Consultation c WHERE " +
           "(:keyword IS NULL OR LOWER(c.diagnostic) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(c.motifConsultation) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "AND (:patientId IS NULL OR c.patientId = :patientId) " +
           "AND (:statut IS NULL OR c.statut = :statut)")
    Page<Consultation> search(
        @Param("keyword") String keyword,
        @Param("patientId") String patientId,
        @Param("statut") StatutConsultation statut,
        Pageable pageable
    );

    // Filtre par date
    List<Consultation> findByDateRendezVousBetween(LocalDateTime start, LocalDateTime end);
    List<Consultation> findByPatientIdAndDateRendezVousBetween(String patientId, LocalDateTime start, LocalDateTime end);
}
