package com.hospitalmanagement.service;


import com.hospitalmanagement.entity.PatientRecord;

import java.util.List;

public interface PatientService {
    // ReturnType   Mehtod Name      User Input(String a OR int b)
    // Post method
    PatientRecord savePatientRecord(PatientRecord patientRecord);
    // Get method
    List<PatientRecord>  showPatientRecord();
    // Put
    PatientRecord updatePatientRecord(PatientRecord patientRecord,int id);
    // Delete
    String deletePatientRecord(int id);
}
