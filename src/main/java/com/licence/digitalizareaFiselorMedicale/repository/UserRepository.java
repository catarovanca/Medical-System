package com.licence.digitalizareaFiselorMedicale.repository;

import com.licence.digitalizareaFiselorMedicale.entity.UserModel;
import com.licence.digitalizareaFiselorMedicale.enums.RoleEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserModel, Integer> {

    Optional<UserModel> findByEmail(String email);

    @Query(value = "SELECT COUNT(*) FROM users u " +
            "JOIN role r ON u.role_id = r.id " +
            "WHERE r.name = :roleName", nativeQuery = true)
    int getTotalUsersByRoleName(@Param("roleName") String adminRole);

    @Query(value = "SELECT COUNT(*) FROM users u " +
            "JOIN role r ON u.role_id = r.id " +
            "WHERE r.name != :roleName", nativeQuery = true)
    int getTotalUsers(@Param("roleName") String adminRole);

    @Query(value = "SELECT u.* FROM users u " +
    "JOIN role r ON u.role_id = r.id " +
    "WHERE r.name = :roleName", nativeQuery = true)
    List<UserModel> getUsersByRoleName(@Param("roleName") String roleName);

    @Query(value = "SELECT users.* FROM users " +
            "JOIN role ON users.role_id = role.id" , nativeQuery = true)
    List<UserModel> getUsers();

    @Query(value = "SELECT * FROM users " +
            "WHERE doctor_id= :doctorID", nativeQuery = true)
    List<UserModel> getPatients(@Param("doctorID") int doctorID);

    @Query(value = "SELECT * FROM users " +
            "WHERE id= :id", nativeQuery = true)
    UserModel getUserById(@Param("id") int id);

}
