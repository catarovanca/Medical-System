package com.licence.digitalizareaFiselorMedicale.controller;


import com.licence.digitalizareaFiselorMedicale.entity.MedicalHistoryModel;
import com.licence.digitalizareaFiselorMedicale.repository.MedicalHistoryRepository;
import com.licence.digitalizareaFiselorMedicale.security.CustomUserDetails;
import org.aspectj.lang.annotation.DeclareWarning;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.ui.Model;
import com.licence.digitalizareaFiselorMedicale.entity.UserModel;
import com.licence.digitalizareaFiselorMedicale.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
public class PatientController {

    @Autowired
    UserRepository userRepository;

    @Autowired
    MedicalHistoryRepository medicalHistoryRepository;

    @GetMapping("/patient-file/{id}")
    public String patientFile(@PathVariable int id, Model model) {
        UserModel patient = userRepository.findById(id).get();
        MedicalHistoryModel medicalHistory = medicalHistoryRepository.getMedicalHistoryByPatientId(id);
        model.addAttribute("patient", patient);
        model.addAttribute("medicalHistory" ,medicalHistory);
        return "patient-file";
    }



    @PostMapping("/patient-medicalhistory")
    public String patientMedicalHistory(@RequestParam int patientId,
                                        @RequestParam(defaultValue = "") String chronic_disease,
                                        @RequestParam(required = false, defaultValue = "") String surgeries,
                                        @RequestParam(required = false, defaultValue = "") String hospitalizations,
                                        @RequestParam(required = false, defaultValue = "") String allergies,
                                        @RequestParam(required = false, defaultValue = "") String current_medications,
                                        @RequestParam(required = false, defaultValue = "") String vaccinations,
                                        @RequestParam(required = false, defaultValue = "") String other_notes) {
        System.out.println("Merge");

        System.out.println(chronic_disease);
        UserModel patient = userRepository.getUserById(patientId);

        MedicalHistoryModel medicalHistory = medicalHistoryRepository.getMedicalHistoryByPatientId(patientId);

        if(medicalHistory == null){
            System.out.println("Nu exista istoric medical");
            MedicalHistoryModel medicalHistoryData = new MedicalHistoryModel();
            medicalHistoryData.setChronic_disease(chronic_disease);
            medicalHistoryData.setSurgeries(surgeries);
            medicalHistoryData.setHospitalizations(hospitalizations);
            medicalHistoryData.setAllergies(allergies);
            medicalHistoryData.setCurrent_medications(current_medications);
            medicalHistoryData.setVaccinations(vaccinations);
            medicalHistoryData.setOther_notes(other_notes);
            medicalHistoryData.setPatient(patient);

            medicalHistoryRepository.save(medicalHistoryData);
        }else {
            System.out.println("Exista istoric medical");
            medicalHistory.setChronic_disease(chronic_disease);
            medicalHistory.setSurgeries(surgeries);
            medicalHistory.setHospitalizations(hospitalizations);
            medicalHistory.setAllergies(allergies);
            medicalHistory.setCurrent_medications(current_medications);
            medicalHistory.setVaccinations(vaccinations);
            medicalHistory.setOther_notes(other_notes);
            medicalHistory.setPatient(patient);

            medicalHistoryRepository.save(medicalHistory);
        }

        // Redirect către GET-ul paginii pacientului (PRG pattern)
        return "redirect:/patient-file/" + patientId;
    }
}
