package com.licence.digitalizareaFiselorMedicale.repository;

import com.licence.digitalizareaFiselorMedicale.entity.RoleModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<RoleModel,Integer> {

    RoleModel findByName(String name);

}
