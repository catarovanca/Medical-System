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

@Controller //controller spune lui Spring ca aceasta clasa contine rute web care returneaza view-uri sau raspunsuri HTTP
public class DoctorController {

    // Prin injectarea din Repository controllerul poate citi si modifica date din DB
    @Autowired
    UserRepository userRepository;

    @Autowired
    RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;  // injectează encoder-ul din AppConfig

    @Autowired
    AppointmentsRepository appointmentsRepository;

    //afisez pagina principala a doctorului
    //primesc doar pacientii care ii apartin acelui doctor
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

    //incarcam programarile doctorului curent
    //luam id-ul doctorului logat si afisam programarile doctorului curent
    @GetMapping("/doctor/appointments")
    public String appointments(Model model,  @AuthenticationPrincipal CustomUserDetails doctorUser) {
        List <AppointmentsModel> appointments = appointmentsRepository.getAppointmentsByDoctorId(doctorUser.getId());
        model.addAttribute("appointments", appointments);

        return "appointments";
    }

    //creez un nou cont de pacient
    //metoda primeste ca paramentrii nume, email, phoneNumber, dateOfBirth
    @PostMapping("/doctor/add-patient")
    public String addPatient(@RequestParam String nume,
                            @RequestParam String email,
                             @RequestParam int phoneNumber,
                            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateOfBirth,
                             @AuthenticationPrincipal CustomUserDetails doctorUser,
                            RedirectAttributes redirectAttributes) {

        //verific daca emailul exista deja
        if (userRepository.findByEmail(email).isPresent()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Email deja folosit!");
            return "redirect:/doctor";
        }

        //caut rolul PATIENT in DB
        RoleModel patientRole = roleRepository.findByName("PATIENT");

        //creez un nou obiect de tip UserModel
        //ii setez numele, emailul, telefonul, data nasterii, rolul si doctorul asociat
        //setez si parola pacientului prin BCrypt
        UserModel patient = new UserModel();
        patient.setName(nume);
        patient.setEmail(email);
        patient.setPassword(passwordEncoder.encode(nume));
        patient.setPhoneNumber(phoneNumber);
        patient.setDoctorId(doctorUser.getId());
        patient.setDateOfBirth(dateOfBirth);
        patient.setRole(patientRole);

        //Salvez in DB
        userRepository.save(patient);

        //trimit mesaj de succes
        redirectAttributes.addFlashAttribute("successMessage",
                "Pacient " + nume + " a fost adăugat cu succes!");
        return "redirect:/doctor";
    }
}
