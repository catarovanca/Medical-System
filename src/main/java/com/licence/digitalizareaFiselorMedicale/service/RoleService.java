package com.licence.digitalizareaFiselorMedicale.service;

import com.licence.digitalizareaFiselorMedicale.entity.RoleModel;
import com.licence.digitalizareaFiselorMedicale.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//marchez clasa ca bean gestionat de Spring, ceea ce ne permite sa il injectam in alte componente
@Component
public class RoleService {

    //injectez din DB
    @Autowired
    private RoleRepository roleRepository;

    //caut un rol dupa numele sau din DB
    public RoleModel getRoleByName(String roleName){
        return roleRepository.findByName(roleName);
    }
}
