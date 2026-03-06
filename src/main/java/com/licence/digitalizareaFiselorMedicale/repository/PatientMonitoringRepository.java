package com.licence.digitalizareaFiselorMedicale.repository;

import com.licence.digitalizareaFiselorMedicale.entity.PatientMonitoringModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientMonitoringRepository extends JpaRepository<PatientMonitoringModel,Integer> {

    @Query(value = "SELECT * FROM `patient-monitoring` " +
    "WHERE patient_id = :patientId ORDER BY id DESC", nativeQuery = true)
    List<PatientMonitoringModel> getMonitoringByPatientId(@Param("patientId") int patient_id);
}
