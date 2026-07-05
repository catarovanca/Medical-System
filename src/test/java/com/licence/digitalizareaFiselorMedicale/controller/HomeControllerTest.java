package com.licence.digitalizareaFiselorMedicale.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.ui.Model;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpSession;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

//unitTest pentru controllerul Spring care simuleaza ce se intampla cand un ultilizator face request catre /home

class HomeControllerTest {

    //creez manual controllerul
    private final HomeController homeController = new HomeController();

    //metoda home muta mesajele din session in model
    // testeaza activeTab-ul
    @Test
    void homeShouldMoveFlashMessagesToModelAndSetActiveTab() {
        HttpSession session = new MockHttpSession(); //creǎm o sesiune falsǎ
        //simulam ca anterior a aparut o eroare sau un mesaj de succes
        session.setAttribute("errorMessage", "Invalid operation");
        session.setAttribute("successMessage", "Saved successfully");

        //creez un request fals unde aceasta simuleaza request-ul
        MockHttpServletRequest request = new MockHttpServletRequest();
        //setez URL-ul unde simulez ca userul intra pe /home/appointments
        request.setRequestURI("/home/appointments");

        //creez modelul
        Model model = new ExtendedModelMap();

        //apelez metoda controlerului unde se executa efectiv metoda home..()
        String view = homeController.home(session, model, request);

        //verific view-ul returnat
        assertEquals("home", view);
        //verific mesajele mutate in model si mesajele din session au ajuns in model
        assertEquals("Invalid operation", model.getAttribute("errorMessage"));
        assertEquals("Saved successfully", model.getAttribute("successMessage"));
        //verific active-tab
        assertEquals("appointments", model.getAttribute("activeTab"));
        //verific ca session a fost curatat si mesajele sunt afisate o singura data iar apoi sterse
        assertNull(session.getAttribute("errorMessage"));
        assertNull(session.getAttribute("successMessage"));
    }

    //al doilea test verifica ce se intampla cand userul intra pe /home
    //adica fara un sub-tab ca si /home/appointments sau /home/patients
    @Test
    void homeShouldDefaultActiveTabToDashboard() {
        //creez o sesiune goala(adica nu pun mesaje sau date in session)
        HttpSession session = new MockHttpSession();
        //simulez un request HTTP
        HttpServletRequest request = new MockHttpServletRequest();
        //aici userul a accesat /home
        ((MockHttpServletRequest) request).setRequestURI("/home");
        //creez modelul unde aici controllerul va pune date pentru view
        Model model = new ExtendedModelMap();

        //apelez metoda
        String view = homeController.home(session, model, request);

        //verific view-ul
        assertEquals("home", view);
        //verific activeTab
        //adica verific daca dashboard-ul devine tab-ul activ
        assertEquals("dashboard", model.getAttribute("activeTab"));
    }
}
