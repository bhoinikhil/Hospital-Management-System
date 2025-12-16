package com.hospitalmanagement.controller;

import com.hospitalmanagement.entity.PatientRecord;
import com.hospitalmanagement.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class HospitalController {
    @Autowired
    PatientService patientService;

    @PostMapping("/savepatient")
    public ResponseEntity<PatientRecord> savePatientRecord(@RequestBody PatientRecord patient){
        PatientRecord updatedPatient = patientService.savePatientRecord(patient);
        return new ResponseEntity<>( updatedPatient, HttpStatus.CREATED);
    }

    @GetMapping("/showrecord")
    public ResponseEntity<List<PatientRecord>>  showAllPatientRecord(){
        List<PatientRecord> allRecord = patientService.showPatientRecord();
        return new ResponseEntity<>(allRecord, HttpStatus.FOUND);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<PatientRecord> updatePatient(@RequestBody PatientRecord patient, @PathVariable("id") int id){
       PatientRecord updatePatient = patientService.updatePatientRecord(patient,id);
       return new ResponseEntity<>(updatePatient, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deletePatient(@PathVariable("id") int id){
         String msg = patientService.deletePatientRecord(id);
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }
}
