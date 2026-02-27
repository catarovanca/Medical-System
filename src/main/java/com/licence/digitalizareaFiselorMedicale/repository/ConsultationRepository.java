package com.licence.digitalizareaFiselorMedicale.repository;

import com.licence.digitalizareaFiselorMedicale.entity.ConsultationModel;
import com.licence.digitalizareaFiselorMedicale.entity.MedicalHistoryModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConsultationRepository extends JpaRepository<ConsultationModel,Integer> {

    @Query(value = "SELECT * FROM consultation " +
            "WHERE patient_id = :patientId" , nativeQuery = true)
    List<ConsultationModel> getConsultationByPatientId(@Param("patientId")int patientId);

    @Query(value = "SELECT * FROM consultation " +
    "WHERE id= :consultationId", nativeQuery = true)
    ConsultationModel getConsultationByConsultationId(@Param("consultationId")int consultationId);

}
