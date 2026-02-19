package com.licence.digitalizareaFiselorMedicale.repository;

import com.licence.digitalizareaFiselorMedicale.entity.MedicalHistoryModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicalHistoryRepository extends JpaRepository<MedicalHistoryModel,Integer> {

}
