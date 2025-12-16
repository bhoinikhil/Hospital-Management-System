package com.hospitalmanagement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class PatientRecord {
    public PatientRecord(){

    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String patientName;
    private String disease;
    private int patientAge;
    private String patientAddress;

    @Override
    public String toString() {
        return "PatientRecord{" +
                "id=" + id +
                ", patientName='" + patientName + '\'' +
                ", disease='" + disease + '\'' +
                ", patientAge=" + patientAge +
                ", patientAddress='" + patientAddress + '\'' +
                '}';
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public void setPatientAge(int patientAge) {
        this.patientAge = patientAge;
    }

    public void setPatientAddress(String patientAddress) {
        this.patientAddress = patientAddress;
    }

    public int getId() {
        return id;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getDisease() {
        return disease;
    }

    public int getPatientAge() {
        return patientAge;
    }

    public String getPatientAddress() {
        return patientAddress;
    }
}
