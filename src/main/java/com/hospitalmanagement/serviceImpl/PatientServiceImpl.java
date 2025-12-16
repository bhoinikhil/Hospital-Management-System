package com.hospitalmanagement.serviceImpl;

import com.hospitalmanagement.entity.PatientRecord;
import com.hospitalmanagement.repository.PatientRepository;
import com.hospitalmanagement.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {
    @Autowired
    PatientRepository pateintRepository;

//    Method for saving patient.
    @Override
    public PatientRecord savePatientRecord(PatientRecord patientRecord) {
        PatientRecord updatedPatient= pateintRepository.save(patientRecord);

        return updatedPatient;
    }
// Method for show all record
    @Override
    public List<PatientRecord> showPatientRecord() {
        List<PatientRecord> patientList =pateintRepository.findAll();
        return patientList;
    }

    @Override
    //
    public PatientRecord updatePatientRecord(PatientRecord patientRecord,int id) {
        PatientRecord patientFromDb = pateintRepository.findById(id).orElseThrow(()-> new IllegalArgumentException());
       // from db                     from user input
        patientFromDb.setPatientName(patientRecord.getPatientName());
        patientFromDb.setPatientAge(patientRecord.getPatientAge());
        patientFromDb.setPatientAddress(patientRecord.getPatientAddress());
        patientFromDb.setDisease(patientRecord.getDisease());
        PatientRecord updatedPatient = pateintRepository.save(patientFromDb);
        return updatedPatient;
    }

    @Override
    public String deletePatientRecord(int id) {
        pateintRepository.deleteById(id);
        return "Deleted successfully";
    }
}
