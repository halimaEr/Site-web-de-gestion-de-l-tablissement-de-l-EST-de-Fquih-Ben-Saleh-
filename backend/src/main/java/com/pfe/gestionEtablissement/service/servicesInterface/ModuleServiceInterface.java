package com.pfe.gestionEtablissement.service.servicesInterface;

import com.pfe.gestionEtablissement.dtos.ModuleDto;
import com.pfe.gestionEtablissement.model.Module;

import java.io.IOException;
import java.util.List;

public interface ModuleServiceInterface {
    public String ajouterModule(Integer sId, Module module) throws IOException;
    public String modifierModule(Integer idModule, Module module) throws IOException ;
    public ModuleDto findModuleById(Integer moduleId);
    public ModuleDto toModuleDto(Module module) ;
    public List<ModuleDto> findAllModules(Integer sId);
    public String supprimerModule(Integer idModule);
    public long nombreModules();
    }
