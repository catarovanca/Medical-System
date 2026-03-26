package com.licence.digitalizareaFiselorMedicale.entity;

import jakarta.persistence.*;

@Entity //marcheaza clasa ca entitate de baza de date
@Table(name = "medicalHistory") //specifică numele tabelului
public class MedicalHistoryModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //seteaza cheia primara auto-incrementata
    private int id;
    private String chronic_disease;
    private String allergies;
    private String surgeries;
    private String hospitalizations;
    private String current_medications;
    private String vaccinations;
    private String other_notes;

    @OneToOne
    @JoinColumn(name = "patient_id", nullable = false, unique = true)
    private UserModel patient;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getChronic_disease() {
        return chronic_disease;
    }

    public void setChronic_disease(String chronic_disease) {
        this.chronic_disease = chronic_disease;
    }

    public String getAllergies() {
        return allergies;
    }

    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }

    public String getSurgeries() {
        return surgeries;
    }

    public void setSurgeries(String surgeries) {
        this.surgeries = surgeries;
    }

    public String getHospitalizations() {
        return hospitalizations;
    }

    public void setHospitalizations(String hospitalizations) {
        this.hospitalizations = hospitalizations;
    }

    public String getCurrent_medications() {
        return current_medications;
    }

    public void setCurrent_medications(String current_medications) {
        this.current_medications = current_medications;
    }

    public String getVaccinations() {
        return vaccinations;
    }

    public void setVaccinations(String vaccinations) {
        this.vaccinations = vaccinations;
    }

    public String getOther_notes() {
        return other_notes;
    }

    public void setOther_notes(String other_notes) {
        this.other_notes = other_notes;
    }

    public UserModel getPatient() {
        return patient;
    }

    public void setPatient(UserModel patient) {
        this.patient = patient;
    }
}
