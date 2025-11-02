package com.pfe.gestionEtablissement.repository;

import com.pfe.gestionEtablissement.model.Semestre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SemestreRepository extends JpaRepository<Semestre,Integer> {
    List<Semestre> findByNom(String nomSemestre);

    Semestre findByNomAndFiliereNomAndAnneeUniversitaire(String nomSemestre, String nomFiliere, String anneeUniversitaire);
    List<Semestre> findAllByFiliereIdAndAnneeUniversitaire(Integer fId, String anneeUniversitaire);

    Optional<Semestre> findByIdAndFiliereId(Integer sId, Integer fId);
    @Query("SELECT DISTINCT s.anneeUniversitaire FROM Semestre s  ORDER BY s.anneeUniversitaire DESC")
    List<String> getYearsOfSemestres();
}
