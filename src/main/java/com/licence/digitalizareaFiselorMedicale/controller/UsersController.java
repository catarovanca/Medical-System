package com.licence.digitalizareaFiselorMedicale.controller;

import com.licence.digitalizareaFiselorMedicale.entity.UserModel;
import com.licence.digitalizareaFiselorMedicale.enums.RoleEnum;
import com.licence.digitalizareaFiselorMedicale.security.CustomUserDetails;
import com.licence.digitalizareaFiselorMedicale.service.RoleService;
import com.licence.digitalizareaFiselorMedicale.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class UsersController {

    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;


    @GetMapping("login")
    public String login(){

        return "login";
    }

    @GetMapping("register")
    public String register(){

        return "register";
    }

    @GetMapping("profileDetails")
    public String profile(){

        return "profileDetails";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute UserModel user, RedirectAttributes redirectAttributes) {
        //seteaza rolul userului(admin)
        //la fiecare inregistrare setez rolul
        user.setRole(roleService.getRoleByName(RoleEnum.ADMIN.getRoleName()));
        //adaug un user in baza de date
        userService.addUser(user);
        // Adăugăm mesajul de succes în RedirectAttributes
        redirectAttributes.addFlashAttribute("message", "Registration successful!");
        // Redirecționăm utilizatorul spre pagina "home" după înregistrare
        return "redirect:/home";  // redirecționează către "/home"
    }


    @GetMapping("/profile")
    public String profile(@AuthenticationPrincipal CustomUserDetails user) {

        System.out.println("User email: " + user.getEmail());
        System.out.println("User id: " + user.getId());

        return "profile";
    }
}
