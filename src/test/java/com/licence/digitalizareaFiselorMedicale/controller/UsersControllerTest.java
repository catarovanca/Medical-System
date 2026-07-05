package com.licence.digitalizareaFiselorMedicale.controller;

import com.licence.digitalizareaFiselorMedicale.entity.RoleModel;
import com.licence.digitalizareaFiselorMedicale.entity.UserModel;
import com.licence.digitalizareaFiselorMedicale.service.RoleService;
import com.licence.digitalizareaFiselorMedicale.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.servlet.mvc.support.RedirectAttributesModelMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

// Activează suportul Mockito în cadrul testelor JUnit 5
@ExtendWith(MockitoExtension.class)
class UsersControllerTest {

    // Creează un obiect mock pentru UserService
    // Nu se execută codul real din serviciu
    @Mock
    private UserService userService;

    // Creează un obiect mock pentru RoleService
    @Mock
    private RoleService roleService;

    // Creează controllerul și injectează automat mock-urile de mai sus
    @InjectMocks
    private UsersController usersController;

    // Marchează această metodă ca test
    @Test
    void loginShouldReturnLoginView() {
        // Verifică dacă metoda login() întoarce numele view-ului "login"
        assertEquals("login", usersController.login());
    }

    @Test
    void registerShouldReturnRegisterView() {
        // Verifică dacă metoda register() întoarce view-ul "register"
        assertEquals("register", usersController.register());
    }

    @Test
    void profileDetailsShouldReturnProfileDetailsView() {
        // Verifică dacă metoda profile() întoarce view-ul "profileDetails"
        assertEquals("profileDetails", usersController.profile());
    }

    @Test
        // Testează întregul proces de înregistrare a unui utilizator
    void registerUserShouldAssignAdminRolePersistUserAndRedirectHome() {
        UserModel user = new UserModel(); //se creeaza un nou user
        user.setEmail("new-admin@example.com"); //setez adresa de email al user-ului

        RoleModel adminRole = new RoleModel(); //se creeaza un nou obiect
        adminRole.setName("Admin"); //setez numele rolului ca "Admin"

        // Definește comportamentul mock-ului:
        // când controllerul cere rolul "Admin",
        // mock-ul va returna obiectul adminRole
        when(roleService.getRoleByName("Admin")).thenReturn(adminRole);

        // Creează un obiect folosit pentru mesajele Flash după redirect
        RedirectAttributesModelMap redirectAttributes = new RedirectAttributesModelMap();
        // Apelează metoda registerUser() din controller
        // Rezultatul este numele paginii către care se face redirect
        String result = usersController.registerUser(user, redirectAttributes);

        // Verifică dacă utilizatorul este redirecționat către /home
        assertEquals("redirect:/home", result);
        // Verifică dacă utilizatorului i-a fost atribuit rolul Admin
        assertEquals(adminRole, user.getRole());
        // Verifică dacă mesajul de succes a fost adăugat în Flash Attributes
        assertEquals("Registration successful!", redirectAttributes.getFlashAttributes().get("message"));

        // Verifică faptul că metoda addUser() a fost apelată o singură dată
        // cu utilizatorul creat
        verify(userService).addUser(user);
        // Verifică faptul că metoda getRoleByName("Admin") a fost apelată
        verify(roleService).getRoleByName("Admin");
    }
}