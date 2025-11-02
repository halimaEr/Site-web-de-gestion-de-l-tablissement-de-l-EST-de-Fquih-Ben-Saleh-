package com.pfe.gestionEtablissement.service.servicesInterface;

import com.pfe.gestionEtablissement.dtos.SemestreDto;
import com.pfe.gestionEtablissement.model.Semestre;

import java.util.List;

public interface SemesterServiceInterface {
    public String ajouterSemestre(Integer fId, Semestre semestre);
    public SemestreDto toSemestreDto(Semestre semestre);
    public List<SemestreDto> findAllSemestres(Integer fId, String anneeUniversitaire);
    public SemestreDto findSemestreById(Integer semestreId);
    public String deleteSemestre(Integer id);
    public String updateSemetstre(Integer sId, Semestre semestre);
    public List<String> getYears();
}
