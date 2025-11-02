package com.pfe.gestionEtablissement.repository;

import com.pfe.gestionEtablissement.model.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Integer> {
    Etudiant findByApogee(long Apogee);

    List<Etudiant> findAllBySemestresId(Integer sId);


    @Query("SELECT e FROM Etudiant e JOIN e.semestres s WHERE s.id = :semestreId")
    List<Etudiant> findBySemestresId(@Param("semestreId") Integer semestreId);
}
