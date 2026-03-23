package com.licence.digitalizareaFiselorMedicale.repository;

import com.licence.digitalizareaFiselorMedicale.entity.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

//@repository marcheaza interfata ca un bean de access la date
@Repository
public interface UserRepository extends JpaRepository<UserModel, Integer> {

    //caut un user dupa email
    Optional<UserModel> findByEmail(String email);

    //Interogare 1:
    //statistici pe roluri:
    //fac un join intre users si role ca sa contorizez cati useri au un anumit rol
    //returneaza doar numarul
    @Query(value = "SELECT COUNT(*) FROM users u " +
            "JOIN role r ON u.role_id = r.id " +
            "WHERE r.name = :roleName", nativeQuery = true)
    int getTotalUsersByRoleName(@Param("roleName") String adminRole);


    //Interogare 2:
    //fac un join intre users si role ca sa contorizez userii care NU sunt de un anumit rol
    //total de doctori + total de pacienti
    @Query(value = "SELECT COUNT(*) FROM users u " +
            "JOIN role r ON u.role_id = r.id " +
            "WHERE r.name != :roleName", nativeQuery = true)
    int getTotalUsers(@Param("roleName") String adminRole);


    //Interogare 3:
    //afisez toti userii care au un anumit rol, ex: doctori sau pacienti
    //folosesc JOIN ca sa filtrez pe role.name
    //returnez o lista de useri dupa rol
    @Query(value = "SELECT u.* FROM users u " +
    "JOIN role r ON u.role_id = r.id " +
    "WHERE r.name = :roleName", nativeQuery = true)
    List<UserModel> getUsersByRoleName(@Param("roleName") String roleName);


    //Interogare 4:
    //iau toti userii ,indiferent de rol cu tot ce au in users
    //returnez o lista cu toti userii unde afisez toti userii sistemului
    @Query(value = "SELECT users.* FROM users " +
            "JOIN role ON users.role_id = role.id" , nativeQuery = true)
    List<UserModel> getUsers();


    //Interogare 5:
    //iau din tabela users
    //filtrez dupa doctor_id care leaga pacientul de doctorul lui
    //returnez o lista de pacienti a unui anumit doctor
    @Query(value = "SELECT * FROM users " +
            "WHERE doctor_id= :doctorID", nativeQuery = true)
    List<UserModel> getPatients(@Param("doctorID") int doctorID);


    //Interogare 6:
    //caut un singur user dupa id
    @Query(value = "SELECT * FROM users " +
            "WHERE id= :id", nativeQuery = true)
    UserModel getUserById(@Param("id") int id);
}
