package com.licence.digitalizareaFiselorMedicale.entity;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity //marcheaza clasa ca entitate de baza de date
@Table(name = "users") //specifică numele tabelului
public class UserModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //seteaza cheia primara auto-incrementata
    private int id;
    private String name;
    private String email;
    private String password;
    private int phoneNumber;
    private String codeDoctor;
    private int doctorId;
    private String status = "activ";

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)

    @Column(name = "dateOfBirth" )
    private LocalDate dateOfBirth;

    // Câmpul pentru data creării
    @Column(name = "created", nullable = false, updatable = false)
    private LocalDateTime created;

    // Câmpul pentru data ultimei actualizări
    @Column(name = "updated", nullable = false)
    private LocalDateTime updated;

    /**
     * Setează data și ora curentă înainte de salvare (la insert).
     */
    @PrePersist
    public void prePersist() {
        LocalDateTime now = LocalDateTime.now();
        this.created = now;
        this.updated = now;
    }

    /**
     * Actualizează data și ora curentă înainte de fiecare update.
     */
    @PreUpdate
    public void preUpdate() {
        this.updated = LocalDateTime.now();
    }


    //fiecare user are un rol(se creaza o coloana default numita role_id)
    @ManyToOne
    private RoleModel role;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getCodeDoctor() {
        return codeDoctor;
    }

    public void setCodeDoctor(String codeDoctor) {
        this.codeDoctor = codeDoctor;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public LocalDateTime getCreated() {
        return created;
    }

    public void setCreated(LocalDateTime created) {
        this.created = created;
    }

    public LocalDateTime getUpdated() {
        return updated;
    }

    public void setUpdated(LocalDateTime updated) {
        this.updated = updated;
    }

    public RoleModel getRole() {
        return role;
    }

    public void setRole(RoleModel role) {
        this.role = role;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
