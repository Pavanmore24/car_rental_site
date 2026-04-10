package com.CarRentalWebsite;


import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.model.Car;
import com.service.CarService;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class CarController {

    @Autowired
    private CarService carService;

    // Get all cars
    @GetMapping("/cars")
    public List<Car> getAllCars() {
        return carService.getAllCars();
    }

    // Rent car
    @PostMapping("/rent/{id}")
    public String rentCar(@PathVariable int id) {
        return carService.rentCar(id);
    }

    // ✅ ADD THIS (IMPORTANT)
    @PostMapping("/register")
    public String registerUser(@RequestBody Map<String, String> data) {
        System.out.println("API HIT"); // 🔥 debug
        return carService.registerUser(data);
    }
}