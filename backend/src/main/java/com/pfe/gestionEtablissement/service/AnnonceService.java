package com.pfe.gestionEtablissement.service;

import com.pfe.gestionEtablissement.model.Annonce;
import com.pfe.gestionEtablissement.repository.AnnonceRepository;
import com.pfe.gestionEtablissement.service.servicesInterface.AnnonceServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AnnonceService implements AnnonceServiceInterface {

    @Autowired
    private AnnonceRepository annonceRepository;
    @Override
    public List<Annonce> getAllAnnonces() {
        return annonceRepository.findAll();
    }

    @Override
    public Annonce getAnnonceById(Long id) {
        return annonceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Annonce not found with id: " + id));
    }

    @Override
    public String saveAnnonce(Annonce annonce) {
        try {
             annonceRepository.save(annonce);
            return "{\"message\":\"Annonce  ajoutée avec succès\"}";
        }catch(Exception e){
            return "{\"erreur\":\"Erreur lors de l'ajout de l'annonce \"}";
        }
    }

    @Override
    public String deleteAnnonce(Long id) {
        if (!annonceRepository.existsById(id)) {
            return "{\"erreur\":\"Annonce n'existe pas \"}";
        }
        annonceRepository.deleteById(id);
        return "{\"message\":\"Annonce supprimée avec succès \"}";
    }

    @Override
    public String updateAnnonce(Long id, Annonce updatedAnnonce) {
        Optional<Annonce> existingAnnonceOptional = annonceRepository.findById(id);
        if (existingAnnonceOptional.isPresent()) {
            Annonce existingAnnonce = existingAnnonceOptional.get();
            existingAnnonce.setTitre(updatedAnnonce.getTitre());
            existingAnnonce.setDescription(updatedAnnonce.getDescription());
            existingAnnonce.setDatePublication(updatedAnnonce.getDatePublication());
            existingAnnonce.setFichiers(updatedAnnonce.getFichiers());
             annonceRepository.save(existingAnnonce);
            return "{\"message\":\"Annonce modifiée avec succès \"}";

        } else {
            return "{\"erreur\":\"Annonce n'existe pas \"}";
        }
    }

    @Override
    public long nombreAnnonces() {
        return annonceRepository.count();
    }

}
