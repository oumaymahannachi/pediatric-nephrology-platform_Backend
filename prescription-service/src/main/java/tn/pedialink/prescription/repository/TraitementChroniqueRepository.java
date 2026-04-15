package tn.pedialink.prescription.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.pedialink.prescription.entity.TraitementChronique;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface TraitementChroniqueRepository extends JpaRepository<TraitementChronique, Long> {

    List<TraitementChronique> findByPatientIdAndActifTrue(String patientId);

    List<TraitementChronique> findByMedecinPrescripteurId(String medecinId);

    @Query("SELECT t FROM TraitementChronique t WHERE t.actif = true AND t.dateProchainRenouvellement BETWEEN :start AND :end")
    List<TraitementChronique> findNeedingRenewalBetween(@Param("start") LocalDate start, @Param("end") LocalDate end);

    @Query("SELECT DISTINCT t FROM TraitementChronique t JOIN t.bilansProgrammes b WHERE t.actif = true AND b.datePrevue BETWEEN :start AND :end AND b.realise = false")
    List<TraitementChronique> findUpcomingBilans(@Param("start") LocalDate start, @Param("end") LocalDate end);

    Optional<TraitementChronique> findByIdAndPatientId(Long id, String patientId);
}
