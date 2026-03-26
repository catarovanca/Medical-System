package com.licence.digitalizareaFiselorMedicale.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Date;

@Entity //marcheaza clasa ca entitate de baza de date
@Table(name = "consultation") //specifică numele tabelului
public class ConsultationModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //seteaza cheia primara auto-incrementata
    private int id;
    private LocalDate consultationDate;
    private String symptoms;
    private String diagnosis;
    private String treatment;
    private String recomendation;
    private String consultation_reason;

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

    public LocalDate getConsultationDate() {
        return consultationDate;
    }

    public void setConsultationDate(LocalDate consultationDate) {
        this.consultationDate = consultationDate;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public String getTreatment() {
        return treatment;
    }

    public void setTreatment(String treatment) {
        this.treatment = treatment;
    }

    public String getRecomendation() {
        return recomendation;
    }

    public void setRecomendation(String recomendation) {
        this.recomendation = recomendation;
    }

    public UserModel getPatient() {
        return patient;
    }

    public void setPatient(UserModel patient) {
        this.patient = patient;
    }

    public String getConsultation_reason() {
        return consultation_reason;
    }

    public void setConsultation_reason(String consultation_reason) {
        this.consultation_reason = consultation_reason;
    }

    public UserModel getDoctor() {
        return doctor;
    }

    public void setDoctor(UserModel doctor) {
        this.doctor = doctor;
    }
}
