package com.licence.digitalizareaFiselorMedicale.repository;

import com.licence.digitalizareaFiselorMedicale.entity.AppointmentsModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

//@repository marcheaza interfata ca un bean de access la date
@Repository
public interface AppointmentsRepository extends JpaRepository<AppointmentsModel, Integer> {
    //extends JpaRepo inseamna ca mosteneste toate operatiile standard oferite de Spring Data JPA, folosind Integer ca tip al cheii primare
    //practic primim metode automat precum findBy, deleteBy ,etc.


    //Interogare 1:
    //cauta in tabela appointments, selecteaza toata coloanele
    //filtreaza dupa doctor_id
    //returneaza toate programarile ale doctorului cu ID-ul respectiv
    @Query(value = "SELECT * FROM appointments " +
                    "WHERE doctor_id = :doctorId" ,nativeQuery = true)
    List<AppointmentsModel> getAppointmentsByDoctorId(@Param("doctorId") int doctorId);



    //Interogare 2:
    //cauta in tabela appointments, selecteaza toata coloanele
    //iau programarile unui doctor si filtreaza programarile dupa data
    //returnez toate programarile unui doctor dupa data
    @Query(value = "SELECT * FROM appointments " +
                    "WHERE doctor_id = :doctorId AND date LIKE :date ",nativeQuery = true)
    List <AppointmentsModel> getAppointmentsByDate(@Param("doctorId") int doctorId,@Param("date") String date);
}

