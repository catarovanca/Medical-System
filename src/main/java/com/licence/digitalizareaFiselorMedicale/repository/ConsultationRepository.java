package com.licence.digitalizareaFiselorMedicale.repository;

import com.licence.digitalizareaFiselorMedicale.entity.ConsultationModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

//@repository marcheaza interfata ca un bean de access la date
@Repository
public interface ConsultationRepository extends JpaRepository<ConsultationModel,Integer> {


    //Interogare 1:
    //caut in tabela consultation
    //filtrez dupa coloana patient_id
    //returnez o lista de consultatii gasite dupa id-ul pacientului
    @Query(value = "SELECT * FROM consultation " +
            "WHERE patient_id = :patientId" , nativeQuery = true)
    List<ConsultationModel> getConsultationByPatientId(@Param("patientId")int patientId);


    //Interogare 2:
    //caut in tabela consultation
    //filtrez dupa consultation_id
    //returnez o consultatie
    @Query(value = "SELECT * FROM consultation " +
    "WHERE id= :consultationId", nativeQuery = true)
    ConsultationModel getConsultationByConsultationId(@Param("consultationId")int consultationId);

}
