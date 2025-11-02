package com.pfe.gestionEtablissement.service.servicesInterface;

import com.pfe.gestionEtablissement.model.Filiere;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface FilierServiceInterface {
    String ajouterFiliere(String nom, String descreption, MultipartFile image) throws IOException;

    List<Filiere> getAllFilieres();

    Filiere getFiliereById(Integer id);

    String updateFiliere(Integer filiereId, String nom, String descreption, MultipartFile image) throws IOException;

    String deleteFiliereById(Integer id);

    long nombreFilieres();
}
