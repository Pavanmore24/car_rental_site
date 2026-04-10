package com.CarRentalWebsite;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com") // 🔥 ADD THIS
public class CarRentalWebsiteApplication {

    public static void main(String[] args) {
        SpringApplication.run(CarRentalWebsiteApplication.class, args);
    }
}