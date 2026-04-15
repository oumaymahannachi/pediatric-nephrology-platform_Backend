package tn.pedialink.prescription.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.pedialink.prescription.entity.Prescription;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {

    List<Prescription> findByPatientIdOrderByDatePrescriptionDesc(String patientId);
    Page<Prescription> findByPatientId(String patientId, Pageable pageable);

    List<Prescription> findByMedecinIdAndStatut(String medecinId, Prescription.StatutPrescription statut);
    Page<Prescription> findByMedecinId(String medecinId, Pageable pageable);

    @Query("SELECT p FROM Prescription p WHERE p.patientId = :patientId AND p.statut = 'ACTIVE' AND p.dateExpiration >= :currentDate")
    List<Prescription> findActiveByPatientId(@Param("patientId") String patientId, @Param("currentDate") LocalDate currentDate);

    @Query("SELECT p FROM Prescription p WHERE p.statut = 'ACTIVE' AND p.dateExpiration BETWEEN :start AND :end")
    List<Prescription> findExpiringBetween(@Param("start") LocalDate start, @Param("end") LocalDate end);

    @Query("SELECT p FROM Prescription p WHERE p.statut = 'ACTIVE' AND p.dateExpiration < :currentDate")
    List<Prescription> findExpiredButNotUpdated(@Param("currentDate") LocalDate currentDate);

    Optional<Prescription> findByIdAndPatientId(Long id, String patientId);

    // Recherche avec pagination
    @Query("SELECT p FROM Prescription p WHERE " +
           "(:keyword IS NULL OR LOWER(p.diagnostic) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "AND (:patientId IS NULL OR p.patientId = :patientId) " +
           "AND (:statut IS NULL OR p.statut = :statut) " +
           "AND (:medecinId IS NULL OR p.medecinId = :medecinId)")
    Page<Prescription> search(
        @Param("keyword") String keyword,
        @Param("patientId") String patientId,
        @Param("medecinId") String medecinId,
        @Param("statut") Prescription.StatutPrescription statut,
        Pageable pageable
    );
}
