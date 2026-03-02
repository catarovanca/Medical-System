package com.licence.digitalizareaFiselorMedicale.controller;


import com.licence.digitalizareaFiselorMedicale.entity.ConsultationModel;
import com.licence.digitalizareaFiselorMedicale.entity.MedicalHistoryModel;
import com.licence.digitalizareaFiselorMedicale.repository.ConsultationRepository;
import com.licence.digitalizareaFiselorMedicale.repository.MedicalHistoryRepository;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import com.licence.digitalizareaFiselorMedicale.entity.UserModel;
import com.licence.digitalizareaFiselorMedicale.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
public class PatientController {

    @Autowired
    UserRepository userRepository;

    @Autowired
    MedicalHistoryRepository medicalHistoryRepository;

    @Autowired
    ConsultationRepository consultationRepository;

    @GetMapping("/patient-file/{id}")
    public String patientFile(@PathVariable int id, Model model) {
        UserModel patient = userRepository.findById(id).get();
        MedicalHistoryModel medicalHistory = medicalHistoryRepository.getMedicalHistoryByPatientId(id);
        List<ConsultationModel> consultation = consultationRepository.getConsultationByPatientId(id);
        model.addAttribute("patient", patient);
        model.addAttribute("medicalHistory" ,medicalHistory);
        model.addAttribute("consultations" , consultation);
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

    @PostMapping("/patient/add-consultation")
    public String addConsultation(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate consultationDate,
            @RequestParam int doctor_id,
            @RequestParam(required = false, defaultValue = "") String consultation_reason,
            @RequestParam(required = false, defaultValue = "") String symptoms,
            @RequestParam(required = false, defaultValue = "") String diagnosis,
            @RequestParam(required = false, defaultValue = "") String recomendation,
            @RequestParam(required = false, defaultValue = "") String treatment,
            @RequestParam int patientId,  // ID pacient din sesiune sau hidden field
            RedirectAttributes redirectAttributes) {

//         1. Verifică dacă consultația există deja pentru data asta
//         if (consultationRepository.existsByPatientIdAndDate(patientId, consultation_date)) {
//             redirectAttributes.addFlashAttribute("errorMessage", "Consultație deja înregistrată!");
//             return "redirect:/patient-file/" + patientId;
//         }

        // 2. Creează consultația
        UserModel doctor = userRepository.getUserById(doctor_id);
        UserModel patient = userRepository.getUserById(patientId);
        ConsultationModel consultation = new ConsultationModel();
        consultation.setConsultationDate(consultationDate);
        consultation.setDoctor(doctor);
        consultation.setConsultation_reason(consultation_reason);
        consultation.setSymptoms(symptoms);
        consultation.setDiagnosis(diagnosis);
        consultation.setRecomendation(recomendation);
        consultation.setTreatment(treatment);
        consultation.setPatient(patient);

        // 3. Salvează
        consultationRepository.save(consultation);

        return "redirect:/patient-file/" + patientId + "?tab=consultation";  // înapoi la pagina pacientului
    }


    @PostMapping("/patient/update-consultation")
    public String updateConsultation(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate consultationDate,
                                     @RequestParam(required = false, defaultValue = "") String consultation_reason,
                                     @RequestParam(required = false, defaultValue = "") String symptoms,
                                     @RequestParam(required = false, defaultValue = "") String diagnosis,
                                     @RequestParam(required = false, defaultValue = "") String recomendation,
                                     @RequestParam(required = false, defaultValue = "") String treatment,
                                     @RequestParam int patientId,
                                     @RequestParam int consultationId){

        //iau din baza de date id-ul consultului
        ConsultationModel consult = consultationRepository.getConsultationByConsultationId(consultationId);
        UserModel patient = userRepository.getUserById(patientId);
        consult.setConsultation_reason(consultation_reason);
        consult.setSymptoms(symptoms);
        consult.setDiagnosis(diagnosis);
        consult.setRecomendation(recomendation);
        consult.setTreatment(treatment);
        consult.setConsultationDate(consultationDate);

        consultationRepository.save(consult);

        return "redirect:/patient-file/" + patientId + "?tab=consultation";
    }

    @DeleteMapping("/patient-file/deleteConsultation/{id}")
    public ResponseEntity<Map<String, Object>> deleteConsultation(@PathVariable int id) {
        try {
            // Verific daca exista consultatia
            Optional<ConsultationModel> consultationOpt = consultationRepository.findById(id);
            if (consultationOpt.isEmpty()) {
                Map<String, Object> response = new HashMap<>();
                response.put("success", false);
                response.put("message", "Consultația nu există!");
                return ResponseEntity.badRequest().body(response);
            }

            consultationRepository.deleteById(id);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Consultație ștearsă cu succes!");
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "Eroare la ștergere: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

}
