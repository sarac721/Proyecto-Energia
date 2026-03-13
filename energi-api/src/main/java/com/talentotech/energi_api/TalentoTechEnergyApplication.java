package com.talentotech.energi_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class TalentoTechEnergyApplication {

	public static void main(String[] args) {
		SpringApplication.run(TalentoTechEnergyApplication.class, args);
	}

}
