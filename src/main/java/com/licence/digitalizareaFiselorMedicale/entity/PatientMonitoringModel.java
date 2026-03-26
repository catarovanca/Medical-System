package com.licence.digitalizareaFiselorMedicale.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity //marcheaza clasa ca entitate de baza de date
@Table(name = "patient-monitoring") //specifică numele tabelului
public class PatientMonitoringModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //seteaza cheia primara auto-incrementata
    private int id;
    private LocalDate date;
    private LocalTime hour;
    private String bloodPressure;
    private String pulse;

    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = true)
    private UserModel patient;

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

    public LocalTime getHour() {
        return hour;
    }

    public void setHour(LocalTime hour) {
        this.hour = hour;
    }

    public String getBloodPressure() {
        return bloodPressure;
    }

    public void setBloodPressure(String bloodPressure) {
        this.bloodPressure = bloodPressure;
    }

    public String getPulse() {
        return pulse;
    }

    public void setPulse(String pulse) {
        this.pulse = pulse;
    }

    public UserModel getPatient() {
        return patient;
    }

    public void setPatient(UserModel patient) {
        this.patient = patient;
    }
}
