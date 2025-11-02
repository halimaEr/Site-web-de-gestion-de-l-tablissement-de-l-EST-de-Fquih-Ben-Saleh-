package com.pfe.gestionEtablissement.service.servicesInterface;

import com.pfe.gestionEtablissement.dtos.NoteDto;
import com.pfe.gestionEtablissement.dtos.NoteEtudiantDto;
import com.pfe.gestionEtablissement.model.Note;

import java.util.List;

public interface NoteServiceInterface  {
    public String ajouterNote(Integer idModule, Long apogee, float valeur);
    public String updateNote(Integer noteId, float nouvelleValeur);
    public String supprimerNote(Integer idNote);
    public NoteDto findNoteById(Integer noteId);
    public NoteDto toNoteDto(Note note);
    public List<NoteDto> findAllNotes(Integer moduleId);
    public List<NoteEtudiantDto> findAllNotesWithEtudiantByModule(Integer moduleId, Integer filiereId, Integer semestreId);
}

