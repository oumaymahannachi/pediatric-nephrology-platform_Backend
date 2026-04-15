package tn.pedialink.dossiermedical.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.pedialink.dossiermedical.entity.Dialyse;
import tn.pedialink.dossiermedical.entity.StatutDialyse;
import tn.pedialink.dossiermedical.entity.TypeDialyse;

import java.util.List;

@Repository
public interface DialyseRepository extends JpaRepository<Dialyse, Long> {

    List<Dialyse> findByPatientId(String patientId);
    List<Dialyse> findByConsultationId(String consultationId);

    // Tri
    List<Dialyse> findByPatientIdOrderByDateSeanceDesc(String patientId);

    // Filtre
    List<Dialyse> findByPatientIdAndStatut(String patientId, StatutDialyse statut);
    List<Dialyse> findByTypeDialyse(TypeDialyse typeDialyse);

    // Pagination
    Page<Dialyse> findByPatientId(String patientId, Pageable pageable);

    // Recherche
    @Query("SELECT d FROM Dialyse d WHERE " +
           "(:keyword IS NULL OR LOWER(d.observations) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(d.complications) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "AND (:patientId IS NULL OR d.patientId = :patientId) " +
           "AND (:statut IS NULL OR d.statut = :statut)")
    Page<Dialyse> search(
        @Param("keyword") String keyword,
        @Param("patientId") String patientId,
        @Param("statut") StatutDialyse statut,
        Pageable pageable
    );
}
