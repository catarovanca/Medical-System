package com.licence.digitalizareaFiselorMedicale.repository;

import com.licence.digitalizareaFiselorMedicale.entity.PatientMonitoringModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

//@repository marcheaza interfata ca un bean de access la date
@Repository
public interface PatientMonitoringRepository extends JpaRepository<PatientMonitoringModel,Integer> {


    //Interogare 1:
    //iau toate coloanele din tabela patient-monitoring
    //filtrez doar randurile pacientului
    //sortez descrescator dupa id, adica ultimele inregistrari apar primele
    //returnez o lista cu toate masuratorile pentru acel pacient
    @Query(value = "SELECT * FROM `patient-monitoring` " +
    "WHERE patient_id = :patientId ORDER BY id DESC", nativeQuery = true)
    List<PatientMonitoringModel> getMonitoringByPatientId(@Param("patientId") int patient_id);
}
