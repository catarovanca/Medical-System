package com.licence.digitalizareaFiselorMedicale.repository;

import com.licence.digitalizareaFiselorMedicale.entity.MedicalHistoryModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

//@repository marcheaza interfata ca un bean de access la date
@Repository
public interface MedicalHistoryRepository extends JpaRepository<MedicalHistoryModel,Integer> {

    //Interogare 1:
    //caut in tabela medical_history
    //filtrez dupa patient_id
    //returnez un istoric medical, toate campurile unui istoric medical dupa id-ul pacientului
    @Query(value = "SELECT * FROM medical_history " +
    "WHERE patient_id = :patientId" , nativeQuery = true)
    MedicalHistoryModel getMedicalHistoryByPatientId(@Param("patientId")int patientId);
}
