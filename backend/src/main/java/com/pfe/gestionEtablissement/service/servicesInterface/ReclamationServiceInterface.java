package com.pfe.gestionEtablissement.service.servicesInterface;

import com.pfe.gestionEtablissement.enumeration.TypeDocument;
import com.pfe.gestionEtablissement.model.Etudiant;
import com.pfe.gestionEtablissement.model.Reclamation;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

public interface ReclamationServiceInterface {
    public String creerReclamation(Etudiant etudiant, TypeDocument typeDocument, String date, String message);
    public Optional<Reclamation> getById(Integer id);
    public List<Reclamation> getAllReclamations();
    public List<Reclamation> rechercherReclamationsParStatut(String statut) ;
    public Reclamation mettreAJourStatutReclamation(Integer reclamationId, String nouveauStatut) ;
    public String accepterEtEnvoyerMail(Integer idRec, String subject, String body, MultipartFile[] files) ;
    public String refuserEtEnvoyerMail(Integer idRec) ;
    public void sendMail(MultipartFile[] files, String to, String subject, String body) ;
    public long nombreReclamation();
    public void supprimerReclamation(Integer id);
    }
