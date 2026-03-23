package com.licence.digitalizareaFiselorMedicale.security;

import com.licence.digitalizareaFiselorMedicale.entity.UserModel;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

//clasa implementeaza UserDetails si ne da access la UserModel si la rolurile userului
public class CustomUserDetails implements UserDetails {

    //incapsulam un userModel
    private final UserModel user;

    public CustomUserDetails(UserModel user) {
        this.user = user;
    }

    public UserModel getUser() {
        return user;
    }

    public int getId() {
        return user.getId();
    }

    public String getEmail() {
        return user.getEmail();
    }

    public String getFullName() {
        return user.getName();
    }

    public Collection<? extends GrantedAuthority> getAuthorities() {
//        return user.getRole().getAuthorities();
        // SAU:
         return List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().getName()));
    }


    //returneaza parola criptata din UserModel
    public String getPassword() {
        return user.getPassword();
    }

    //la login lucrez cu email-ul ca si userName
    public String getUsername() {
        return user.getEmail();
    }

    //toti userii sunt intotdeauna activi si neblocati
    public boolean isAccountNonExpired() { return true; }
    public boolean isAccountNonLocked() { return true; }
    public boolean isCredentialsNonExpired() { return true; }
    public boolean isEnabled() { return true; }
}


