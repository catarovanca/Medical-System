package com.licence.digitalizareaFiselorMedicale.service;

import com.licence.digitalizareaFiselorMedicale.entity.RoleModel;
import com.licence.digitalizareaFiselorMedicale.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;


    public RoleModel getRoleByName(String roleName){
        return roleRepository.findByName(roleName);
    }

}
