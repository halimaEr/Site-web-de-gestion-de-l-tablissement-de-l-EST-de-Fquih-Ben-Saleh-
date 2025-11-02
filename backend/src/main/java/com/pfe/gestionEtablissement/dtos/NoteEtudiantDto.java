package com.pfe.gestionEtablissement.dtos;

import lombok.Data;

@Data
public class NoteEtudiantDto {
    private Integer idnote;
    private Long apogee;
    private String nom;
    private String prenom;
    private Float note;
}
