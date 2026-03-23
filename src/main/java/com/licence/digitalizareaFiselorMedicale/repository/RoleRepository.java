package com.licence.digitalizareaFiselorMedicale.repository;

import com.licence.digitalizareaFiselorMedicale.entity.RoleModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//@repository marcheaza interfata ca un bean de access la date
@Repository
public interface RoleRepository extends JpaRepository<RoleModel,Integer> {

    //primesc direct un roleName dupa valoarea name(ex: "Admin","Doctor","Patient")
    //daca nu exista niciun rol cu acel name, metoda returneaza null
    RoleModel findByName(String name);
}
