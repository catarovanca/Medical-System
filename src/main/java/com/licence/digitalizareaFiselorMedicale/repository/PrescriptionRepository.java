package com.licence.digitalizareaFiselorMedicale.repository;

import com.licence.digitalizareaFiselorMedicale.entity.PrescriptionModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrescriptionRepository extends JpaRepository<PrescriptionModel,Integer> {

    @Query(value = "SELECT * FROM prescription " +
            "WHERE patient_id = :patientId" , nativeQuery = true)
    List <PrescriptionModel> getPrescriptionByPatientId(@Param("patientId")int patientId);

    @Query(value = "SELECT * FROM prescription " +
            "WHERE id= :prescriptionId", nativeQuery = true)
    PrescriptionModel getPrescriptionByPrescriptionId(@Param("prescriptionId")int prescriptionId);

    @Query(value = "SELECT * FROM prescription " +
            "WHERE consultation_id= :consultationId", nativeQuery = true)
    List <PrescriptionModel> getPrescriptionByConsultationId(@Param("consultationId")int consultationId);


}
