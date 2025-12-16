package com.hospitalmanagement.repository;

import com.hospitalmanagement.entity.PatientRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<PatientRecord,Integer> {
}
