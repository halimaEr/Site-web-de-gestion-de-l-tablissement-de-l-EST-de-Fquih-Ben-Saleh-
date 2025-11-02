package com.pfe.gestionEtablissement.service.servicesInterface;

import com.pfe.gestionEtablissement.model.Annonce;

import java.util.List;

public interface AnnonceServiceInterface {
    public List<Annonce> getAllAnnonces();
    public Annonce getAnnonceById(Long id);
    public String saveAnnonce(Annonce annonce);
    public String deleteAnnonce(Long id);
    public String updateAnnonce(Long id, Annonce updatedAnnonce);
    public long nombreAnnonces();
}
