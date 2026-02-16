package com.licence.digitalizareaFiselorMedicale.security;

import com.licence.digitalizareaFiselorMedicale.entity.UserModel;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class CustomUserDetails implements UserDetails {

    private final UserModel user;

    public CustomUserDetails(UserModel user) {
        this.user = user;
    }

    public UserModel getUser() {
        return user;
    }

    // 👉 acces rapid la câmpuri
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


    public String getPassword() {
        return user.getPassword();
    }


    public String getUsername() {
        return user.getEmail();
    }

    public boolean isAccountNonExpired() { return true; }
    public boolean isAccountNonLocked() { return true; }
    public boolean isCredentialsNonExpired() { return true; }
    public boolean isEnabled() { return true; }
}


