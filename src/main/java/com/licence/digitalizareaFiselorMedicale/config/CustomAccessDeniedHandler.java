package com.licence.digitalizareaFiselorMedicale.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component //Spring creeaza automat un bean pt aceasta clasa
public class CustomAccessDeniedHandler implements AccessDeniedHandler {


    //metoda handle se apeleaza atunci cand un user incearca sa acceseze o resursa dar nu are rolul de admin
    @Override
    public void handle(HttpServletRequest request,
                       HttpServletResponse response,
                       AccessDeniedException accessDeniedException) throws IOException, ServletException {

        // Pune mesajul în session (ca flash message)
        request.getSession().setAttribute("errorMessage",
                "Nu ai acces la această pagină! Doar adminii pot vedea panoul de control.");

        // Redirecționează pe home
        response.sendRedirect("/home");
    }
}
