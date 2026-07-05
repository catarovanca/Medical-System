package com.licence.digitalizareaFiselorMedicale.service;

import com.licence.digitalizareaFiselorMedicale.entity.RoleModel;
import com.licence.digitalizareaFiselorMedicale.repository.RoleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

// Activează suportul Mockito în cadrul testelor JUnit 5
@ExtendWith(MockitoExtension.class)
class RoleServiceTest {

    // Creează un mock al RoleRepository.
    // Repository-ul real nu va fi apelat
    @Mock
    private RoleRepository roleRepository;

    // Creează un obiect RoleService și injectează automat
    // mock-ul roleRepository în acesta
    @InjectMocks
    private RoleService roleService;

    // Marchează metoda ca test
    @Test
    void getRoleByNameShouldReturnRoleFromRepository() {
        RoleModel role = new RoleModel(); //se creeaza un obiect nou
        role.setName("DOCTOR"); // se seteaza numele rolului ca "DOCTOR"

        // Definește comportamentul mock-ului:
        // dacă este apelată metoda findByName("DOCTOR"),
        // atunci va fi returnat obiectul role creat mai sus
        when(roleRepository.findByName("DOCTOR")).thenReturn(role);

        // Apelează metoda din service care este testată
        RoleModel result = roleService.getRoleByName("DOCTOR");

        // Verifică dacă obiectul returnat are numele "DOCTOR"
        assertEquals("DOCTOR", result.getName());
        // Verifică faptul că metoda findByName("DOCTOR")
        // din repository a fost apelată
        verify(roleRepository).findByName("DOCTOR");
    }
}
