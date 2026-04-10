package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.model.Car;

@Repository   // 🔥 IMPORTANT
public interface CarRepository extends JpaRepository<Car, Integer> {

}