package com.pfe.gestionEtablissement.service.servicesInterface;

import com.pfe.gestionEtablissement.dtos.EtudiantDetails;
import com.pfe.gestionEtablissement.dtos.EtudiantDto;
import com.pfe.gestionEtablissement.model.AuthenticationResponse;
import com.pfe.gestionEtablissement.model.Etudiant;
import com.pfe.gestionEtablissement.model.Semestre;

import java.util.List;
import java.util.Map;

public interface EtudiantServiceInterface {
    AuthenticationResponse registerEtd(Integer sId, Etudiant etudiant);

    AuthenticationResponse updateEtudiant(Integer etudiantId, Etudiant etudiant);

    List<EtudiantDto> findAllEtudiants(Integer sId);

    EtudiantDto findEtudiantById(Integer etudiantId);

    EtudiantDetails getEtudiantDetailsById(Integer etudiantId);

    List<Map<String, Object>> getInfosEtudiantAvecNotes(Etudiant etudiant);

    Etudiant getEtudiantByApogee(long apogee);

    String changerSemestre(Etudiant etudiant, Semestre nouveauSemestre);

    String deleteEtudiant(Integer etudiantId);

    long nombreEtudiants();

    EtudiantDto toEtudiantDto(Etudiant etudiant);
}
