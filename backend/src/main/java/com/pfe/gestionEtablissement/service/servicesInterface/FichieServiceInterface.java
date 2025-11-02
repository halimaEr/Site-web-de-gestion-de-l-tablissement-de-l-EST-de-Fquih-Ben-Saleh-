package com.pfe.gestionEtablissement.service.servicesInterface;

import com.pfe.gestionEtablissement.model.Fichier;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface FichieServiceInterface {
    public String ajouterFichierAAnnonce(Long annonceId,String type, MultipartFile file) throws IOException ;
    public String mettreAJourFichierDeAnnonce(Long annonceId, Integer fichierId,String type, MultipartFile nouveauFichier) throws IOException;
    public String supprimerFichierDeAnnonce(Long annonceId, Integer fichierId) ;
    public List<Fichier> obtenirFichiersDeAnnonce(Long annonceId) ;
    public Fichier obtenirFichierDeAnnonce(Long annonceId, Integer fichierId);

    }

