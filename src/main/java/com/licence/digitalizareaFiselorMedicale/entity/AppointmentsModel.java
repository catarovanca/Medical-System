package com.licence.digitalizareaFiselorMedicale.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity //marcheaza clasa ca entitate de baza de date
@Table(name = "appointments") //specifică numele tabelului
public class AppointmentsModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //seteaza cheia primara auto-incrementata
    private int id;
    private LocalDate date;
    private LocalTime time;
    private String reasonOfAppointment;

    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private UserModel patient;

    @ManyToOne
    @JoinColumn(name = "doctor_id", nullable = false)
    private UserModel doctor;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public String getReasonOfAppointment() {
        return reasonOfAppointment;
    }

    public void setReasonOfAppointment(String reasonOfAppointment) {
        this.reasonOfAppointment = reasonOfAppointment;
    }

    public UserModel getPatient() {
        return patient;
    }

    public void setPatient(UserModel patient) {
        this.patient = patient;
    }

    public UserModel getDoctor() {
        return doctor;
    }

    public void setDoctor(UserModel doctor) {
        this.doctor = doctor;
    }
}
