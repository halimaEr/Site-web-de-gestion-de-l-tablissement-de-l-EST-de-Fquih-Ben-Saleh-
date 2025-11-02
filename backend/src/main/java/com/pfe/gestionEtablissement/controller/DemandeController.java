package com.pfe.gestionEtablissement.controller;

import com.pfe.gestionEtablissement.enumeration.TypeDocument;
import com.pfe.gestionEtablissement.model.Demande;
import com.pfe.gestionEtablissement.model.Etudiant;
import com.pfe.gestionEtablissement.repository.EmailRepository;
import com.pfe.gestionEtablissement.repository.EtudiantRepository;
import com.pfe.gestionEtablissement.service.AuthenticationService;
import com.pfe.gestionEtablissement.service.DemandeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;
@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class DemandeController {

    @Autowired
    private DemandeService demandeService;
    @Autowired
    private EtudiantRepository etudiantRepository;


    @GetMapping("/dashboard/demandes/{id}")
    public ResponseEntity<Demande> getDemandeById(@PathVariable Integer id) {
        Demande demande = demandeService.getById(id);
        return ResponseEntity.ok(demande);
    }

    @GetMapping("/dashboard/demandes")
    public ResponseEntity<List<Demande>> getAllDemandes() {
        List<Demande> demandes = demandeService.getAllDemandes();
        return ResponseEntity.ok().body(demandes);
    }

    @GetMapping("/dashboard/demandes/statut")
    public ResponseEntity<List<Demande>> rechercherDemandesParStatut(@RequestParam String statut) {
        List<Demande> demandes = demandeService.rechercherDemandesParStatut(statut);
        return ResponseEntity.ok().body(demandes);
    }



    @GetMapping("/dashboard/demandes/en-cours")
    public ResponseEntity<List<Demande>> getDemandesEnAttente() {
        List<Demande> demandesEnAttente = demandeService.rechercherDemandesParStatut("En attente");
        return ResponseEntity.ok(demandesEnAttente);
    }
    @GetMapping("demandes/nombre")
    public long nombreTotalDemandes() {
        return demandeService.nombreDemandes();
    }

    @PostMapping("/profil/demandes")
    public ResponseEntity<String> creerDemande(@RequestBody CreerDemandeRequest request) {
        Etudiant etudiant = etudiantRepository.findByApogee(request.getApogee());
        //        System.out.println("HHHHHHHHHH"+etudiant);
        return ResponseEntity.ok(demandeService.creerDemande(etudiant, request.getTypeDocument(), request.getDateDemande()));
    }

    @PostMapping("/dashboard/demandes/{idd}/accepter-et-envoyer-mail")
    public ResponseEntity<String> accepterEtEnvoyerMail(@PathVariable("idd") Integer idd, @RequestParam String subject,
                                                         @RequestParam String body,
                                                         @RequestParam("files") MultipartFile[] files) {
        return ResponseEntity.ok(demandeService.accepterEtEnvoyerMail(idd, subject, body, files));
    }
    @PostMapping("/dashboard/demandes/{idd}/refuser-et-envoyer-mail")
    public ResponseEntity<String> refuserEtEnvoyerMail(@PathVariable("idd") Integer idd,
                                                        @RequestParam String subject,
                                                        @RequestParam String body) {
        return ResponseEntity.ok(demandeService.refuserEtEnvoyerMail(idd, subject, body));
    }

    @DeleteMapping("/dashborad/demandes/supprimer/{id}")
    public void supprimerDemande(@PathVariable Integer id) {
        demandeService.supprimerDemande(id);
    }

    public static class CreerDemandeRequest {
        private long apogee;
        private String username;
        private String cin;
        private TypeDocument typeDocument;
        private String dateDemande;

        // Getters and setters

        public String getCin() {
            return cin;
        }

        public void setCin(String cin) {
            this.cin = cin;
        }

        public long getApogee() {
            return apogee;
        }

        public void setApogee(long apogee) {
            this.apogee = apogee;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public TypeDocument getTypeDocument() {
            return typeDocument;
        }

        public void setTypeDocument(TypeDocument typeDocument) {
            this.typeDocument = typeDocument;
        }

        public String getDateDemande() {
            return dateDemande;
        }

        public void setDateDemande(String dateDemande) {
            this.dateDemande = dateDemande;
        }
    }

}
