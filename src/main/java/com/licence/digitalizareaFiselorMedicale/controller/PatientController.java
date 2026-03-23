package com.licence.digitalizareaFiselorMedicale.controller;


import com.licence.digitalizareaFiselorMedicale.entity.*;
import com.licence.digitalizareaFiselorMedicale.repository.*;
import com.licence.digitalizareaFiselorMedicale.security.CustomUserDetails;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;


//controller spune lui Spring ca aceasta clasa contine rute web care returneaza view-uri
@Controller
public class PatientController {

    //prin injectarea repository-urilor avem acces la users, istoric medical, consultatii, prescriptii, monitorizare si programari
    @Autowired
    UserRepository userRepository;

    @Autowired
    MedicalHistoryRepository medicalHistoryRepository;

    @Autowired
    ConsultationRepository consultationRepository;

    @Autowired
    PrescriptionRepository prescriptionRepository;

    @Autowired
    PatientMonitoringRepository patientMonitoringRepository;

    @Autowired
    AppointmentsRepository appointmentsRepository;

    //afisez fisa medicala a unui pacient dupa id
    //iau pacientul din DB, istoricul medical,consultatiile si prescriptiile
    //pun toate aceste obiecte in model, ca apoi sa le afisez in .html
    @GetMapping("/patient-file/{id}")
    public String patientFile(@PathVariable int id, Model model) {
        UserModel patient = userRepository.findById(id).get();
        MedicalHistoryModel medicalHistory = medicalHistoryRepository.getMedicalHistoryByPatientId(id);
        List<ConsultationModel> consultation = consultationRepository.getConsultationByPatientId(id);
        List <PrescriptionModel> prescription = prescriptionRepository.getPrescriptionByPatientId(id);
        model.addAttribute("patient", patient);
        model.addAttribute("medicalHistory" ,medicalHistory);
        model.addAttribute("consultations" , consultation);
        model.addAttribute("numberOfConsultations", consultation.toArray().length);
        model.addAttribute("prescriptions",prescription);
        model.addAttribute("numberOfPrescriptions",prescription.toArray().length);
        return "patient-file";
    }

    //afisez pagina personala a pacientului logat
    @GetMapping("/patient")
    public String patient(Model model, @AuthenticationPrincipal CustomUserDetails patientUser){
        //iau istoricul medical din DB dupa id-ul pacientului
        MedicalHistoryModel medicalHistory = medicalHistoryRepository.getMedicalHistoryByPatientId(patientUser.getId());
        //transform in liste din istoricul medical unde iau campuri ca text prin virgule
        //adica afisez elegant in HTML , ca elemente separate, nu ca un singur string lung
        List<String> allergies = Arrays.stream(medicalHistory.getAllergies().split(",")).map(String::trim)  // șterge spații
                .collect(Collectors.toList());
        List<String> chronic_disease = Arrays.stream(medicalHistory.getChronic_disease().split(",")).map(String::trim)  // șterge spații
                .collect(Collectors.toList());
        List<String> current_medications = Arrays.stream(medicalHistory.getCurrent_medications().split(",")).map(String::trim)  // șterge spații
                .collect(Collectors.toList());
        List<String> vaccinations = Arrays.stream(medicalHistory.getVaccinations().split(",")).map(String::trim)  // șterge spații
                .collect(Collectors.toList());
        List<String> surgeries = Arrays.stream(medicalHistory.getSurgeries().split(",")).map(String::trim)  // șterge spații
                .collect(Collectors.toList());
        List<String> hospitalizations= Arrays.stream(medicalHistory.getHospitalizations().split(",")).map(String::trim)  // șterge spații
                .collect(Collectors.toList());


        //iau consultatiile dupa id-ul pacientului
        List<ConsultationModel> consultation = consultationRepository.getConsultationByPatientId(patientUser.getId());
        //prescriptiile pe consultatii, intr-un MAP(dictionar)
        Map<Integer, List<PrescriptionModel>> dict = new HashMap<>();
        for(int i = 0; i < consultation.size();i++){
            dict.put(consultation.get(i).getId(), prescriptionRepository.getPrescriptionByConsultationId(consultation.get(i).getId()));
        }

        //iau prescriptiile dupa id-ul pacientului
        List<PrescriptionModel> prescriptionModel = prescriptionRepository.getPrescriptionByPatientId(patientUser.getId());

        //iau inregistrariile de monitorizare dupa id-ul pacientului
        List <PatientMonitoringModel> monitoring = patientMonitoringRepository.getMonitoringByPatientId(patientUser.getId());

        String minDateTomorrow = LocalDate.now().plusDays(1)
                .format(DateTimeFormatter.ISO_LOCAL_DATE);  // "2026-03-11"

        //pun toate aceste obiecte mai jos in model ca sa le afisez in HTML
        model.addAttribute("minDateTomorrow", minDateTomorrow);
        model.addAttribute("allergies",allergies);
        model.addAttribute("chronic_disease",chronic_disease);
        model.addAttribute("current_medications",current_medications);
        model.addAttribute("vaccinations",vaccinations);
        model.addAttribute("surgeries",surgeries);
        model.addAttribute("hospitalizations",hospitalizations);
        model.addAttribute("medicalHistory",medicalHistory);
        model.addAttribute("consultations",consultation);
        model.addAttribute("prescriptions",dict);
        model.addAttribute("prescriptData",prescriptionModel);
        model.addAttribute("monitoring" , monitoring);
        return "patient";
    }


    //returnez view-ul de programari
    @GetMapping("/appointments")
    public String appointments(){

        return "appointments";
    }

    //calculez orele libere pt o anumita data
    @PostMapping("/availableHours")
    @ResponseBody
    public List<String> availableHours(@RequestParam String date, @AuthenticationPrincipal CustomUserDetails patientUser){

        //pentru pacientul logat iau doctorul lui
        int doctorId = patientUser.getUser().getDoctorId();
        //caut programarile existente in acea zi
        List<AppointmentsModel> programari = appointmentsRepository.getAppointmentsByDate(doctorId, "%" + date + "%");
        // Generează toate sloturile posibile
        Set<LocalTime> ocupate = programari.stream()
                .map(AppointmentsModel::getTime)
                .collect(Collectors.toSet());

        // construiesc lista de ore disponibile 08:00-18:00 la 30min
        List<String> oreLibere = new ArrayList<>();
        LocalTime current = LocalTime.of(8, 0);
        while (!current.isAfter(LocalTime.of(18, 0))) {
            if (!ocupate.contains(current)) {
                oreLibere.add(current.format(DateTimeFormatter.ofPattern("HH:mm")));
            }
            current = current.plusMinutes(30);
        }

        //returnez lista de ore libere ca JSON
        return oreLibere;
    }

    //creez programarea
    @PostMapping("/patient/appointments")
    public String createAppointment(@RequestParam String reasonOfAppointment,
                                    @RequestParam String date,
                                    @RequestParam String time,
                                    @AuthenticationPrincipal CustomUserDetails patientUser,
                                    RedirectAttributes redirectAttributes){

        try {
            LocalDate data = LocalDate.parse(date);    // transformă "2026-03-10"
            LocalTime ora = LocalTime.parse(time);     // transformă "14:30"

            LocalDate azi = LocalDate.now();
            if (data.isBefore(azi)) {
                redirectAttributes.addFlashAttribute("error", "Data trebuie să fie azi sau viitoare");
                return "redirect:/patient";
            }


            // verific intervalul
            if (ora.isBefore(LocalTime.of(8, 0)) || ora.isAfter(LocalTime.of(18, 0))) {
                redirectAttributes.addFlashAttribute("error", "Ora 08:00-18:00");
                return "redirect:/patient";
            }

            AppointmentsModel appointments = new AppointmentsModel();
            UserModel patient = userRepository.findById(patientUser.getId()).get();
            UserModel doctor = userRepository.findById(patientUser.getUser().getDoctorId()).get();
            //setez
            appointments.setReasonOfAppointment(reasonOfAppointment);
            appointments.setPatient(patient);
            appointments.setDoctor(doctor);
            appointments.setDate(data);
            appointments.setTime(ora);

            List<AppointmentsModel> programari = appointmentsRepository
                    .getAppointmentsByDate(doctor.getId(), "%" + data.toString() + "%");
            if (programari.stream().anyMatch(a -> a.getTime().equals(ora))) {
                redirectAttributes.addFlashAttribute("error", "Ora ocupată!");
                return "redirect:/patient";
            }
            appointmentsRepository.save(appointments);
            redirectAttributes.addFlashAttribute("success", "Programare salvată!");

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Date/oră invalide");
        }
        return "redirect:/patient";
    }


    //monitorizarea pacientului
    @PostMapping("/patient-monitoring")
    public String monitoringPatient(@RequestParam String bloodPressure,
                                    @RequestParam String pulse,
                                    @AuthenticationPrincipal CustomUserDetails patientUser){

        //creez un obiect de tip PacientMonitoringModel
        PatientMonitoringModel monitoringPatient = new PatientMonitoringModel();
        UserModel patient = userRepository.getUserById(patientUser.getId());
        //ii setez pacientul, data si ora curenta
        monitoringPatient.setBloodPressure(bloodPressure);
        monitoringPatient.setPulse(pulse);
        monitoringPatient.setPatient(patient);
        monitoringPatient.setDate(LocalDate.now());
        monitoringPatient.setHour(LocalTime.now());

        //salvez in DB
        patientMonitoringRepository.save(monitoringPatient);

        return "redirect:/patient";
    }

    //creez istoricul medical
    //mai intai verific daca exista , daca nu creez unul nou
    //daca exista ,il actualizez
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

        // Redirect către GET-ul paginii pacientului
        return "redirect:/patient-file/" + patientId;
    }

    //adaug consultatie noua pentru un pacient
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

        // creez consultația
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

        // salvez in DB
        consultationRepository.save(consultation);

        return "redirect:/patient-file/" + patientId + "?tab=consultation";  // înapoi la pagina pacientului
    }

    //aici editez o consultatie existenta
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

        //iau din baza de date dupa id-ul consultului
        ConsultationModel consult = consultationRepository.getConsultationByConsultationId(consultationId);
        UserModel patient = userRepository.getUserById(patientId);
        consult.setConsultation_reason(consultation_reason);
        consult.setSymptoms(symptoms);
        consult.setDiagnosis(diagnosis);
        consult.setRecomendation(recomendation);
        consult.setTreatment(treatment);
        consult.setConsultationDate(consultationDate);

        //salvez in DB
        consultationRepository.save(consult);

        return "redirect:/patient-file/" + patientId + "?tab=consultation";
    }

    //sterg consultatia dupa id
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

            //sterg dupa id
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

    //creez o prescriptie pentru un pacient, legata de o consultatie
    @PostMapping("/patient/add-prescription")
    public String addPrescription(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate prescription_date,
                                  @RequestParam(required = false, defaultValue = "") String medication,
                                  @RequestParam(required = false, defaultValue = "") String dosage,
                                  @RequestParam(required = false, defaultValue = "") String frequency,
                                  @RequestParam(required = false, defaultValue = "") String duration,
                                  @RequestParam(required = false, defaultValue = "") String notes,
                                  @RequestParam int patientId, // ID pacient din sesiune sau hidden field
                                  @RequestParam(required = false, defaultValue = "") int consultation_id
                                    ){

        UserModel patient = userRepository.getUserById(patientId);
        ConsultationModel consultation = consultationRepository.getConsultationByConsultationId(consultation_id);
        PrescriptionModel prescription = new PrescriptionModel();
        prescription.setPatient(patient);
        prescription.setPrescriptionDate(prescription_date);
        prescription.setMedication(medication);
        prescription.setDosage(dosage);
        prescription.setFrequency(frequency);
        prescription.setDuration(duration);
        prescription.setNotes(notes);
        prescription.setConsultation(consultation);

        //salvez in DB
        prescriptionRepository.save(prescription);

        return "redirect:/patient-file/" + patientId + "?tab=prescription";
    }

    //modific o prescriptie existenta
    @PostMapping("/patient/update-prescription")
    public String updatePrescription(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate prescriptionDate,
            @RequestParam(required = false, defaultValue = "") String medication,
            @RequestParam(required = false, defaultValue = "") String dosage,
            @RequestParam(required = false, defaultValue = "") String frequency,
            @RequestParam(required = false, defaultValue = "") String duration,
            @RequestParam(required = false, defaultValue = "") String notes,
            @RequestParam int patientId,
            @RequestParam int prescriptionId){

        //iau din baza de date id-ul prescriptiei
        PrescriptionModel prescription  = prescriptionRepository.getPrescriptionByPrescriptionId(prescriptionId);
        UserModel patient = userRepository.getUserById(patientId);
        prescription.setMedication(medication);
        prescription.setPrescriptionDate(prescriptionDate);
        prescription.setDosage(dosage);
        prescription.setFrequency(frequency);
        prescription.setDuration(duration);
        prescription.setNotes(notes);

        //salvez in DB
        prescriptionRepository.save(prescription);

        return "redirect:/patient-file/" + patientId + "?tab=prescription";
    }

    //sterg o prescriptie dupa id
    @DeleteMapping("/patient-file/deletePrescription/{id}")
    public ResponseEntity<Map<String, Object>> deletePrescription(@PathVariable int id) {
        try {
            // Verific dacă există prescripția
            Optional<PrescriptionModel> prescriptionOpt = prescriptionRepository.findById(id);
            if (prescriptionOpt.isEmpty()) {
                Map<String, Object> response = new HashMap<>();
                response.put("success", false);
                response.put("message", "Prescripția nu există!");
                return ResponseEntity.badRequest().body(response);
            }
            prescriptionRepository.deleteById(id);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Prescripție ștearsă cu succes!");
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "Eroare la ștergere: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response) ;
        }
    }
}
