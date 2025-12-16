package com.hospitalmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class HospitalManagementApplication {

	public static void main(String[] args) {
        System.err.println("Starting");
        SpringApplication.run(HospitalManagementApplication.class, args);
        System.err.println("Ending");
	}

}
