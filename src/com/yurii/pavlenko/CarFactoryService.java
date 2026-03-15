package com.yurii.pavlenko;

/**
 * Service class simulating the car factory assembly line.
 */
public class CarFactoryService {

    public Car assembleFull(String brand, String model, int year) {
        return new Car(brand, model, year);
    }

    public Car assembleModern(String brand, String model) {
        return new Car(brand, model);
    }

    public Car assembleDefault() {
        return new Car();
    }
}