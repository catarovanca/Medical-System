package com.licence.digitalizareaFiselorMedicale.repository;

import com.licence.digitalizareaFiselorMedicale.entity.AppointmentsModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppointmentsRepository extends JpaRepository<AppointmentsModel, Integer> {

    @Query(value = "SELECT * FROM appointments " +
                    "WHERE doctor_id = :doctorId" ,nativeQuery = true)
    List<AppointmentsModel> getAppointmentsByDoctorId(@Param("doctorId") int doctorId);


    @Query(value = "SELECT * FROM appointments " +
                    "WHERE doctor_id = :doctorId AND date LIKE :date ",nativeQuery = true)
    List <AppointmentsModel> getAppointmentsByDate(@Param("doctorId") int doctorId,@Param("date") String date);
}

