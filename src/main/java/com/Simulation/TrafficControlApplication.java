package com.Simulation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;


@EnableScheduling
@SpringBootApplication
public class TrafficControlApplication {

	public static void main(String[] args) {
		SpringApplication.run(TrafficControlApplication.class, args);
	}

}
