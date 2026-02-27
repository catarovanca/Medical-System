package com.licence.digitalizareaFiselorMedicale.repository;

import com.licence.digitalizareaFiselorMedicale.entity.MedicalHistoryModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicalHistoryRepository extends JpaRepository<MedicalHistoryModel,Integer> {

    @Query(value = "SELECT * FROM medical_history " +
    "WHERE patient_id = :patientId" , nativeQuery = true)
    MedicalHistoryModel getMedicalHistoryByPatientId(@Param("patientId")int patientId);
}
