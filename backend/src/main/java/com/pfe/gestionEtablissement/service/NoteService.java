package com.pfe.gestionEtablissement.service;

import com.pfe.gestionEtablissement.dtos.EmploiDto;
import com.pfe.gestionEtablissement.dtos.NoteDto;
import com.pfe.gestionEtablissement.dtos.NoteEtudiantDto;
import com.pfe.gestionEtablissement.model.EmploiDeTemps;
import com.pfe.gestionEtablissement.model.Etudiant;
import com.pfe.gestionEtablissement.model.Module;
import com.pfe.gestionEtablissement.model.Note;
import com.pfe.gestionEtablissement.repository.EtudiantRepository;
import com.pfe.gestionEtablissement.repository.ModuleRepository;
import com.pfe.gestionEtablissement.repository.NoteRepository;
import com.pfe.gestionEtablissement.service.servicesInterface.NoteServiceInterface;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class NoteService implements NoteServiceInterface {
    @Autowired
    private EtudiantRepository etudiantRepository;
    @Autowired
    private ModuleRepository moduleRepository;
    @Autowired
    private NoteRepository noteRepository;
    @Override
    public String ajouterNote(Integer idModule, Long apogee, float valeur) {
        Module module = moduleRepository.findById(idModule)
                .orElseThrow(() -> new IllegalArgumentException("Module non trouvé avec l'ID: " + idModule));

        Etudiant etudiant = etudiantRepository.findByApogee(apogee);
        if(etudiant != null) {
            Note note = new Note();
            note.setModule(module);
            note.setEtudiant(etudiant);
            note.setValeur(valeur);
            noteRepository.save(note);
            return "{\"message\":\"Note ajoutée avec succès\"}";
        }else {
            return "{\"message\":\"etudiant non trouvee\"}";
        }

    }

    @Override
    public String updateNote(Integer noteId, float nouvelleValeur) {
        Optional<Note> noteOptional = noteRepository.findById(noteId);
        Note note = noteOptional.orElseThrow(() ->
                new RuntimeException("Note introuvable avec l'ID : " + noteId));
        note.setValeur(nouvelleValeur);
        noteRepository.save(note);
        return "{\"message\":\"Note modifiée avec succès\"}";
    }
    @Override
    public String supprimerNote(Integer idNote) {
        Note note = noteRepository.findById(idNote)
                .orElseThrow(() -> new IllegalArgumentException("Note non trouvée avec l'ID: " + idNote));

        noteRepository.delete(note);

        return "{\"message\":\"Note supprimée avec succès\"}";
    }
    @Override
    public NoteDto findNoteById(Integer noteId) {
        Note note=noteRepository.findById(noteId).orElseThrow(()->new EntityNotFoundException("Note not found with id "+ noteId));
        return toNoteDto(note);
    }
    @Override
    public NoteDto toNoteDto(Note note) {
        return new NoteDto(note);
    }
    @Override
    public List<NoteDto> findAllNotes(Integer moduleId) {
        return noteRepository.findAllNotesByModuleId(moduleId)
                .stream()
                .map(this::toNoteDto)
                .collect(Collectors.toList());
    }
    @Override
    public List<NoteEtudiantDto> findAllNotesWithEtudiantByModule(Integer moduleId, Integer filiereId, Integer semestreId) {
        // Optionnel : validation que le module appartient au semestre et à la filière
        if (!moduleRepository.existsByIdAndSemestreIdAndSemestreFiliereId(moduleId, semestreId, filiereId)) {
            throw new IllegalArgumentException("Module non associé à cette filière/semestre.");
        }

        // Récupérer tous les étudiants inscrits dans ce semestre
        List<Etudiant> etudiants = etudiantRepository.findBySemestresId(semestreId);

        // Récupérer toutes les notes existantes pour ce module
        List<Note> notesExistantes = noteRepository.findByModuleId(moduleId);

        // Créer une map pour accéder rapidement à la note d’un étudiant
        Map<Long, Note> noteMap = new HashMap<>();
        for (Note n : notesExistantes) {
            noteMap.put(n.getEtudiant().getApogee(), n);
        }

        // Construire la liste de DTO
        return etudiants.stream().map(etudiant -> {
            NoteEtudiantDto dto = new NoteEtudiantDto();
            dto.setIdnote(noteMap.get(etudiant.getApogee()) != null ? noteMap.get(etudiant.getApogee()).getId() : null);
            dto.setApogee(etudiant.getApogee());
            dto.setNom(etudiant.getLastName());
            dto.setPrenom(etudiant.getFirstName());
            dto.setNote(noteMap.get(etudiant.getApogee()) != null ? noteMap.get(etudiant.getApogee()).getValeur() : null);
            return dto;
        }).collect(Collectors.toList());
    }


}
