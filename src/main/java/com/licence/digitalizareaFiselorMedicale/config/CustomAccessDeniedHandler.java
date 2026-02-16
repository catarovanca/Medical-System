package com.licence.digitalizareaFiselorMedicale.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CustomAccessDeniedHandler implements AccessDeniedHandler {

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
