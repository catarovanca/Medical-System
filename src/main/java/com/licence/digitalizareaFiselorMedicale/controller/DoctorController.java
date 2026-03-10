package com.licence.digitalizareaFiselorMedicale.controller;


import com.licence.digitalizareaFiselorMedicale.entity.AppointmentsModel;
import com.licence.digitalizareaFiselorMedicale.entity.RoleModel;
import com.licence.digitalizareaFiselorMedicale.entity.UserModel;
import com.licence.digitalizareaFiselorMedicale.repository.AppointmentsRepository;
import com.licence.digitalizareaFiselorMedicale.repository.RoleRepository;
import com.licence.digitalizareaFiselorMedicale.repository.UserRepository;
import com.licence.digitalizareaFiselorMedicale.security.CustomUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

@Controller
public class DoctorController {

    @Autowired
    UserRepository userRepository;

    @Autowired
    RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;  // injectează encoder-ul din AppConfig

    @Autowired
    AppointmentsRepository appointmentsRepository;


    @GetMapping("/doctor")
    public String doctor(Model model, @AuthenticationPrincipal CustomUserDetails user) {
        // Pregatim datele pe care dorim sa le transmitem spre HTML
        int doctorId = userRepository.findByEmail(user.getUsername()).get().getId();  // username = email
        List<UserModel> pacienti = userRepository.getPatients(doctorId);

        System.out.println("pacientii: "+pacienti.size());

        //transmitem date spre HTML
        model.addAttribute("allPatients", pacienti);

        //ii spunem ce HTML sa ne afiseze
        return "doctor";
    }


    @GetMapping("/doctor/appointments")
    public String appointments(Model model,  @AuthenticationPrincipal CustomUserDetails doctorUser) {
        List <AppointmentsModel> appointments = appointmentsRepository.getAppointmentsByDoctorId(doctorUser.getId());
        model.addAttribute("appointments", appointments);

        return "appointments";
    }


    @PostMapping("/doctor/add-patient")
    public String addPatient(@RequestParam String nume,
                            @RequestParam String email,
                             @RequestParam int phoneNumber,
                            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateOfBirth,
                             @AuthenticationPrincipal CustomUserDetails doctorUser,
                            RedirectAttributes redirectAttributes) {

        // 1. Verifică email unic
        if (userRepository.findByEmail(email).isPresent()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Email deja folosit!");
            return "redirect:/doctor";
        }

        // 2. Găsește rolul PATIENT (DIRECT, fără Optional!)
        RoleModel patientRole = roleRepository.findByName("PATIENT");

        // 3. Creează pacientul
        UserModel patient = new UserModel();
        patient.setName(nume);
        patient.setEmail(email);
        patient.setPassword(passwordEncoder.encode(nume));
        patient.setPhoneNumber(phoneNumber);
        patient.setDoctorId(doctorUser.getId());
        patient.setDateOfBirth(dateOfBirth);
        patient.setRole(patientRole);

        // 4. Salvează (created/updated automatic)
        userRepository.save(patient);

        redirectAttributes.addFlashAttribute("successMessage",
                "Pacient " + nume + " a fost adăugat cu succes!");
        return "redirect:/doctor";
    }
}
