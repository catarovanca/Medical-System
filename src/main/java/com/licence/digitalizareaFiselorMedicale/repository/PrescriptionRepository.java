package com.licence.digitalizareaFiselorMedicale.repository;

import com.licence.digitalizareaFiselorMedicale.entity.PrescriptionModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

//@repository marcheaza interfata ca un bean de access la date
@Repository
public interface PrescriptionRepository extends JpaRepository<PrescriptionModel,Integer> {

    //Interogare 1:
    //iau toate prescriptiile din tabela prescription
    //filtrez dupa id-ul pacientului
    //returnez o lista cu toate prescriptiile pacientului
    @Query(value = "SELECT * FROM prescription " +
            "WHERE patient_id = :patientId" , nativeQuery = true)
    List <PrescriptionModel> getPrescriptionByPatientId(@Param("patientId")int patientId);


    //Interogare 2:
    //iau toate prescriptiile din tabela prescription
    //filtrez o prescriptie dupa id
    //returnez o prescriptie
    //pot folosii cand vreau sa editez o prescriptie, caut dupa id, o modific si o salvez din nou
    @Query(value = "SELECT * FROM prescription " +
            "WHERE id= :prescriptionId", nativeQuery = true)
    PrescriptionModel getPrescriptionByPrescriptionId(@Param("prescriptionId")int prescriptionId);


    //Interogare 3:
    //iau toate prescriptiile din tabela prescription, legate de o anumita consultatie
    //returnez o lista de prescriptii asociate unei anumite consultatii
    @Query(value = "SELECT * FROM prescription " +
            "WHERE consultation_id= :consultationId", nativeQuery = true)
    List <PrescriptionModel> getPrescriptionByConsultationId(@Param("consultationId")int consultationId);
}
