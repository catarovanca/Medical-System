package com.licence.digitalizareaFiselorMedicale.controller;


import org.springframework.ui.Model;
import com.licence.digitalizareaFiselorMedicale.entity.UserModel;
import com.licence.digitalizareaFiselorMedicale.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PatientController {

    @Autowired
    UserRepository userRepository;

    @GetMapping("/patient-file/{id}")
    public String patientFile(@PathVariable int id, Model model) {
        UserModel patient = userRepository.findById(id).get();

        model.addAttribute("patient", patient);


        return "patient-file";
    }
}
