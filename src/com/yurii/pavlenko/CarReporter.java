package com.yurii.pavlenko;

/**
 * Service responsible for car data presentation (Quality Control).
 */
public class CarReporter {
    public void printCarDetails(Car car) {
        System.out.println(car.carBrand + " " + car.carModel + " " + car.productionYear);
    }
}