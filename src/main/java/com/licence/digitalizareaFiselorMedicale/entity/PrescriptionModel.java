package com.licence.digitalizareaFiselorMedicale.entity;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "prescription")
public class PrescriptionModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private Date prescriptionDate;
    private String medication;
    private String dosage;
    private String frequency;
    private String duration;
    private String notes;

    @ManyToOne
    @JoinColumn(name = "consultation_id", nullable = false)
    private ConsultationModel consultation;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getPrescriptionDate() {
        return prescriptionDate;
    }

    public void setPrescriptionDate(Date prescriptionDate) {
        this.prescriptionDate = prescriptionDate;
    }

    public String getMedication() {
        return medication;
    }

    public void setMedication(String medication) {
        this.medication = medication;
    }

    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public String getFrequency() {
        return frequency;
    }

    public void setFrequency(String frequency) {
        this.frequency = frequency;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public ConsultationModel getConsultation() {
        return consultation;
    }

    public void setConsultation(ConsultationModel consultation) {
        this.consultation = consultation;
    }
}
