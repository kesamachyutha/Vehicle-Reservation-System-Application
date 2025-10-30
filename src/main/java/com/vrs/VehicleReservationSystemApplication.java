package com.vrs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class VehicleReservationSystemApplication {
	public static void main(String[] args) {
		SpringApplication.run(VehicleReservationSystemApplication.class, args);
		System.out.println("Started Vehicle Reservation System Application!!!");
	}
}
