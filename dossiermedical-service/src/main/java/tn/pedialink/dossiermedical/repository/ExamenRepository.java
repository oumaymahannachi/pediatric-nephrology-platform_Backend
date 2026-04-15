package tn.pedialink.dossiermedical.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.pedialink.dossiermedical.entity.Examen;
import tn.pedialink.dossiermedical.entity.TypeExamen;

import java.util.List;

@Repository
public interface ExamenRepository extends JpaRepository<Examen, Long> {

    List<Examen> findByPatientId(String patientId);
    List<Examen> findByPatientIdAndTypeExamen(String patientId, TypeExamen typeExamen);
    List<Examen> findByConsultationId(String consultationId);

    // Tri
    List<Examen> findByPatientIdOrderByDateExamenDesc(String patientId);

    // Pagination
    Page<Examen> findByPatientId(String patientId, Pageable pageable);

    // Recherche
    @Query("SELECT e FROM Examen e WHERE " +
           "(:keyword IS NULL OR LOWER(e.nomExamen) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(e.interpretation) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "AND (:patientId IS NULL OR e.patientId = :patientId) " +
           "AND (:typeExamen IS NULL OR e.typeExamen = :typeExamen)")
    Page<Examen> search(
        @Param("keyword") String keyword,
        @Param("patientId") String patientId,
        @Param("typeExamen") TypeExamen typeExamen,
        Pageable pageable
    );
}
