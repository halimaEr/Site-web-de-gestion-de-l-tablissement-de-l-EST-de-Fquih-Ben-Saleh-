package com.pfe.gestionEtablissement.service.servicesInterface;


import com.pfe.gestionEtablissement.enumeration.TypeDocument;
import com.pfe.gestionEtablissement.model.Demande;
import com.pfe.gestionEtablissement.model.Etudiant;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface DemandeServiceInterface {
    public String creerDemande(Etudiant etudiant, TypeDocument typeDocument, String date);

    public Demande getById(Integer id);

    public List<Demande> getAllDemandes();

    public List<Demande> rechercherDemandesParStatut(String statut);

    public String accepterEtEnvoyerMail(Integer idd, String subject, String body, MultipartFile[] files);

    public String refuserEtEnvoyerMail(Integer idd, String subject, String body);

    public void supprimerDemande(Integer id);
    public void sendMail(MultipartFile[] files, String to, String subject, String body) ;
    public Demande mettreAJourStatutDemande(Integer demandeId, String nouveauStatut) ;
    public long nombreDemandes();
}
