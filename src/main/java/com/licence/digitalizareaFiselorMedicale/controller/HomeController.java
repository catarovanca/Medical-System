package com.licence.digitalizareaFiselorMedicale.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

//controller spune lui Spring ca aceasta clasa contine rute web care returneaza view-uri
@Controller
//pune un prefix comun pentru toate rutele din clasa
@RequestMapping("/home")
public class HomeController {

    @GetMapping  // prinde /home, /home/, /home/ceva
    public String home(HttpSession session, Model model, HttpServletRequest request) {

        // Scoate mesajul din session și pune-l în Model pentru Thymeleaf
        String errorMessage = (String) session.getAttribute("errorMessage");
        if (errorMessage != null) {
            model.addAttribute("errorMessage", errorMessage);
            session.removeAttribute("errorMessage");  // șterge ca să nu apară la refresh
        }

        //dupa prima afisare le sterge din sesiune mesajul
        String successMessage = (String) session.getAttribute("successMessage");
        if (successMessage != null) {
            model.addAttribute("successMessage", successMessage);
            session.removeAttribute("successMessage");
        }

        // detectează tab activ
        String path = request.getRequestURI().replace("/home", "").replaceAll("/", "");
        model.addAttribute("activeTab", path.isEmpty() ? "dashboard" : path);

        return "home";
    }
}
