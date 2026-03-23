package com.licence.digitalizareaFiselorMedicale.controller;

import com.licence.digitalizareaFiselorMedicale.entity.RoleModel;
import com.licence.digitalizareaFiselorMedicale.entity.UserModel;
import com.licence.digitalizareaFiselorMedicale.enums.RoleEnum;
import com.licence.digitalizareaFiselorMedicale.repository.RoleRepository;
import com.licence.digitalizareaFiselorMedicale.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.Map;

@Controller //controller spune lui Spring ca aceasta clasa contine rute web care returneaza view-uri sau raspunsuri HTTP
public class AdminController {


    // Prin injectarea din Repository controllerul poate citi si modifica date din DB si poate cripta parolele inainte de salvare

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;  // injectează encoder-ul din AppConfig

    @Autowired
    private RoleRepository roleRepository;


    //pregatesc datele pentru admin panel
    //construiesc pagina de admin si pun in Model mai multe date pentru view-ul admin.html
    @GetMapping("/admin")
    public String admin(Model model){
        model.addAttribute("totalDoctors", userRepository.getTotalUsersByRoleName(RoleEnum.DOCTOR.getRoleName()));
        model.addAttribute("totalPatients", userRepository.getTotalUsersByRoleName(RoleEnum.PATIENT.getRoleName()));
        model.addAttribute("totalUsers", userRepository.getTotalUsers(RoleEnum.ADMIN.toString()));
        model.addAttribute("usersDoctor", userRepository.getUsersByRoleName(RoleEnum.DOCTOR.getRoleName()));
        model.addAttribute("allUsers", userRepository.getUsers());
        return "admin";
    }


    //creez un nou cont de doctor
    @PostMapping("/admin/add-doctor")
    public String addDoctor(@RequestParam String nume,
                            @RequestParam String codeDoctor,
                            @RequestParam String email,
                            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateOfBirth,
                            @RequestParam int phoneNumber,
                            RedirectAttributes redirectAttributes) {

        //verific daca email-ul exista deja , sa evit duplicatele
        if (userRepository.findByEmail(email).isPresent()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Email deja folosit!");
            return "redirect:/admin";
        }

        //caut rolul DOCTOR in DB
        RoleModel doctorRole = roleRepository.findByName("DOCTOR");

        //creez un obiect de tip UserModel, apoi ii setez numele, codul, email-ul, telefonul, data nasterii si rolul
        //setez parola ca fiind passwordEncoder.encode(codeDoctor)
        UserModel doctor = new UserModel();
        doctor.setName(nume);
        doctor.setCodeDoctor(codeDoctor);
        doctor.setEmail(email);
        doctor.setPassword(passwordEncoder.encode(codeDoctor));
        doctor.setPhoneNumber(phoneNumber);
        doctor.setDoctorId(0);
        doctor.setDateOfBirth(dateOfBirth);
        doctor.setRole(doctorRole);  // ✅ Acum e OK!

        //salvez in DB
        userRepository.save(doctor);

        redirectAttributes.addFlashAttribute("successMessage",
                "Doctor " + nume + " a fost adăugat cu succes!");
        return "redirect:/admin";
    }

    //metoda de schimbare status
    //primeste ca parametrii un id de user si un body JSON
    @PostMapping("/admin/toggle-user-status/{id}")
    public ResponseEntity<Map<String, Object>> toggleUserStatus(@PathVariable int id, @RequestBody Map<String, String> body) {
        try {
            //caut userul dupa id
            UserModel user = userRepository.findById(id).orElse(null);
            //verific daca userul ii gol sau ii admin sa nu ii schimbe statusul
            if (user == null || RoleEnum.ADMIN.getRoleName().equals(user.getRole().getName())) {
                return ResponseEntity.badRequest().build();
            }

            String newStatus = body.get("status");
            user.setStatus(newStatus);
            //salvez in DB
            userRepository.save(user);

            return ResponseEntity.ok(Map.of("success", true));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    //metoda sterge un user dupa id
    @DeleteMapping("/admin/deleteUser/{id}")
    public ResponseEntity<Map<String, Object>> deleteUser(@PathVariable int id) {
        try {
            //caut in DB dupa id
            UserModel user = userRepository.findById(id).orElse(null);
            //verific sa nu fie admin ca sa nu sterg un cont cu privilegii
            if (user == null || RoleEnum.ADMIN.equals(user.getRole().getName())) {
                return ResponseEntity.badRequest().body(Map.of("success", false, "message", "User nu există"));
            }
            //salvez in DB
            userRepository.delete(user);
            return ResponseEntity.ok(Map.of("success", true));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of("success", false));
        }
    }

}
