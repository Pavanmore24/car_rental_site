package com.service;

import java.util.List;
import java.util.Map;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.model.Car;
import com.repository.CarRepository;

@Service
public class CarService {

    @Autowired
    private CarRepository carRepository;

    // ✅ Get all cars
    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    // ✅ Rent a car
    public String rentCar(int id) {
        Car car = carRepository.findById(id).orElse(null);
        if (car == null) {
            return "Car not found";
        }
        if (!car.isAvailable()) {
            return "Car is already rented";
        }

        car.setAvailable(false);
        carRepository.save(car);
        return "Car rented successfully";
    }

    // ✅ Register user (JDBC)
    public String registerUser(Map<String, String> data) {
        try {
            // 🔥 Debug: check data received
            System.out.println("DATA RECEIVED: " + data);

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/car_rental_website", "root", "Parry@1234"
            );

            String query = "INSERT INTO users(fullName,email,phone,pickupDate,carType,comments) VALUES (?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, data.get("fullName"));
            ps.setString(2, data.get("email"));
            ps.setString(3, data.get("phone"));
            ps.setString(4, data.get("pickupDate"));
            ps.setString(5, data.get("carType"));
            ps.setString(6, data.get("comments"));

            int rows = ps.executeUpdate();

            // 🔥 Debug: check insert success
            System.out.println("Inserted rows: " + rows);

            return "success";

        } catch (Exception e) {
            System.out.println("ERROR OCCURRED:");
            e.printStackTrace(); // 🔥 print real DB error
            return "error";
        }
    }
}