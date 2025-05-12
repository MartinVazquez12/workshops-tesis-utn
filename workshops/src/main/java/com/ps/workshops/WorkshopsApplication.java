package com.ps.workshops;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class WorkshopsApplication {

	public static void main(String[] args) {
		SpringApplication.run(WorkshopsApplication.class, args);
	}

}
