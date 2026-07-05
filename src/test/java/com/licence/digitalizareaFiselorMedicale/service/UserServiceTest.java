package com.licence.digitalizareaFiselorMedicale.service;

import com.licence.digitalizareaFiselorMedicale.entity.UserModel;
import com.licence.digitalizareaFiselorMedicale.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

// Activează suportul Mockito în cadrul testelor JUnit 5
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    // Creează un mock al UserRepository
    // Repository-ul real nu va fi utilizat
    @Mock
    private UserRepository userRepository;

    // Creează un mock al PasswordEncoder
    // Astfel nu se execută algoritmul real de criptare
    @Mock
    private PasswordEncoder passwordEncoder;

    // Creează obiectul UserService și injectează automat
    // mock-urile userRepository și passwordEncoder
    @InjectMocks
    private UserService userService;


    @Test
    void addUserShouldEncodePasswordAndSaveUser() {
        UserModel user = new UserModel(); //setam un nou user
        user.setEmail("admin@example.com"); //setam adresa de email
        user.setPassword("plain-password"); //setam parola inainte de criptare

        // Definește comportamentul mock-ului: când se cere criptarea parolei "plain-password",
        // va fi returnat textul "encoded-password"
        when(passwordEncoder.encode("plain-password")).thenReturn("encoded-password");

        userService.addUser(user); // apelam metoda testatǎ

        // Creează un ArgumentCaptor pentru a captura obiectul trimis către metoda save() din repository
        ArgumentCaptor<UserModel> captor = ArgumentCaptor.forClass(UserModel.class);
        // Verifică dacă metoda save() a fost apelată și capturează utilizatorul transmis acesteia
        verify(userRepository).save(captor.capture());

        UserModel savedUser = captor.getValue(); //obtinem userul capturat
        // Verifică dacă parola utilizatorului a fost criptată înainte de salvare
        assertEquals("encoded-password", savedUser.getPassword());
        // Verifică dacă email-ul a rămas neschimbat
        assertEquals("admin@example.com", savedUser.getEmail());
    }
}
