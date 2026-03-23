package com.licence.digitalizareaFiselorMedicale.config;

import com.licence.digitalizareaFiselorMedicale.entity.UserModel;
import com.licence.digitalizareaFiselorMedicale.repository.UserRepository;
import com.licence.digitalizareaFiselorMedicale.security.CustomUserDetails;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration // marchez clasa ca o clasa de configurare
@EnableWebSecurity // pornesc SpringSecurity
public class AppConfig implements WebMvcConfigurer {


    //am definit un passwordEncoder pentru a cripta/verifica parolele
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();  //BCrypt este un algoritm standard pt parole
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, CustomAccessDeniedHandler customAccessDeniedHandler) throws Exception {
        http
                .authorizeHttpRequests(authz -> authz
                        .requestMatchers("/register", "/login", "/home", "/css/**", "/js/**", "/images/**", "/webjars/**").permitAll()    //aceste URL-uri sunt accesibile fara autentificare,adica sunt publice
                        .requestMatchers("/admin").hasRole("Admin") // /admin poate fi accesat doar de ROLE_Admin
                        .anyRequest().authenticated() // orice alt request trebuie facut de un user logat
                )

                //cand un user este logat dar nu are permisiuni ,folosesc un handler personalizat ca sa controlez ce se intampla
                .exceptionHandling(ex -> ex
                        .accessDeniedHandler(customAccessDeniedHandler))

                //pagina /login este ruta /login iar dupa un login reusit userul este redirectionat la pagina de /home
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/home", true)
                        .successHandler((request, response, authentication) -> {
                            request.getSession().setAttribute("successMessage", "Autentificare reușită!");
                            response.sendRedirect("/home");
                        })
                        .permitAll()
                )
                .csrf(csrf -> csrf.disable());

        return http.build();
    }


    //leg securitatea de modelul de user din DB
    @Bean
    public UserDetailsService userDetailsService(UserRepository userRepository) {
        return username -> {
            UserModel user = userRepository.findByEmail(username)
                    .orElseThrow(() ->
                            new UsernameNotFoundException("User not found: " + username));

            return new CustomUserDetails(user);
        };
    }

    //Spring MVC adauga resursele de tip WebJars
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/webjars/**")
                .addResourceLocations("classpath:/META-INF/resources/webjars/")
                .resourceChain(false);
    }
}
