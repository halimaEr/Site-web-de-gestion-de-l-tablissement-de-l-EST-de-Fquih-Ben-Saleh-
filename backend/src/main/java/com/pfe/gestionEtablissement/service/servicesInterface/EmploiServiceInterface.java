package com.pfe.gestionEtablissement.service.servicesInterface;

import com.pfe.gestionEtablissement.dtos.EmploiDto;
import com.pfe.gestionEtablissement.model.EmploiDeTemps;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface EmploiServiceInterface {
    public String ajouterEmploi(Integer sId, MultipartFile file)throws IOException ;

    public String modifierEmploi(Integer idEmploi, MultipartFile fichier)throws IOException ;

    public EmploiDto findEmploiById(Integer emploiId);
    public EmploiDto toEmploiDto(EmploiDeTemps emploiDeTemps);
    public List<EmploiDto> findAllEmploiDeTemps(Integer sId);
    public String supprimerEmploi(Integer idEmploi);
    public EmploiDeTemps getEmploiById(Integer id);
}

