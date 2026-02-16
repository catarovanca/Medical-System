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

@Controller
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;  // injectează encoder-ul din AppConfig

    @Autowired
    private RoleRepository roleRepository;

    @GetMapping("/admin")
    public String admin(Model model){
        model.addAttribute("totalDoctors", userRepository.getTotalUsersByRoleName(RoleEnum.DOCTOR.getRoleName()));
        model.addAttribute("totalPatients", userRepository.getTotalUsersByRoleName(RoleEnum.PATIENT.getRoleName()));
        model.addAttribute("totalUsers", userRepository.getTotalUsers(RoleEnum.ADMIN.toString()));
        model.addAttribute("usersDoctor", userRepository.getUsersByRoleName(RoleEnum.DOCTOR.getRoleName()));
        model.addAttribute("allUsers", userRepository.getUsers());
        return "admin";
    }


    @PostMapping("/admin/add-doctor")
    public String addDoctor(@RequestParam String nume,
                            @RequestParam String codeDoctor,
                            @RequestParam String email,
                            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateOfBirth,
                            @RequestParam int phoneNumber,
                            RedirectAttributes redirectAttributes) {

        // 1. Verifică email unic
        if (userRepository.findByEmail(email).isPresent()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Email deja folosit!");
            return "redirect:/admin";
        }

        // 2. Găsește rolul DOCTOR (DIRECT, fără Optional!)
        RoleModel doctorRole = roleRepository.findByName("DOCTOR");

        // 3. Creează doctorul
        UserModel doctor = new UserModel();
        doctor.setName(nume);
        doctor.setCodeDoctor(codeDoctor);
        doctor.setEmail(email);
        doctor.setPassword(passwordEncoder.encode(codeDoctor));
        doctor.setPhoneNumber(phoneNumber);
        doctor.setDoctorId(0);
        doctor.setDateOfBirth(dateOfBirth);
        doctor.setRole(doctorRole);  // ✅ Acum e OK!

        // 4. Salvează (created/updated automatic)
        userRepository.save(doctor);

        redirectAttributes.addFlashAttribute("successMessage",
                "Doctor " + nume + " a fost adăugat cu succes!");
        return "redirect:/admin";
    }


    @PostMapping("/admin/toggle-user-status/{id}")
    public ResponseEntity<Map<String, Object>> toggleUserStatus(@PathVariable int id, @RequestBody Map<String, String> body) {
        try {
            UserModel user = userRepository.findById(id).orElse(null);
            if (user == null || RoleEnum.ADMIN.getRoleName().equals(user.getRole().getName())) { //daca userul ii gol sau ii admin sa nu ii schimbe statusul
                return ResponseEntity.badRequest().build();
            }

            String newStatus = body.get("status");
            user.setStatus(newStatus);
            userRepository.save(user);

            return ResponseEntity.ok(Map.of("success", true));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @DeleteMapping("/admin/deleteUser/{id}")
    public ResponseEntity<Map<String, Object>> deleteUser(@PathVariable int id) {
        try {
            UserModel user = userRepository.findById(id).orElse(null);
            if (user == null || RoleEnum.ADMIN.equals(user.getRole().getName())) {
                return ResponseEntity.badRequest().body(Map.of("success", false, "message", "User nu există"));
            }

            userRepository.delete(user);
            return ResponseEntity.ok(Map.of("success", true));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of("success", false));
        }
    }

}
