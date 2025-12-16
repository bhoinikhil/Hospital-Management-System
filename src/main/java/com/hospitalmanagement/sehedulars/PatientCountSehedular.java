package com.hospitalmanagement.sehedulars;

import com.hospitalmanagement.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class PatientCountSehedular {
    @Autowired
    PatientRepository patientRepository;

    @Scheduled(fixedDelay = 10000)
    void countPatient(){
        long totalPatient = patientRepository.count();
        System.err.println("Total Patient in Hospital : "+ totalPatient);
    }
}
// Schedular in Spring -->
// Step 1 : Add Stereotype
// 1. class level In custom class haveing @Component.
//    This stereotype Explicitly Load The Class.
// 2. The Class having main method give @EnableScheduling
// 3. Method Level Stereotype -
//    - @Bean - it Automatically called method When Class load
//    - @Scheduled - it called The Method After Some interval
//    - @Scheduled(fixedDelay = 1000) : it called Method After one Second (1 sec = 1000 ms)
//    - @Scheduled(cron = "*/10 * * * * *") : cron expression Provide Exact Date And time.
//         ( "*/10 * * * * *" --> this run after 10 sec)