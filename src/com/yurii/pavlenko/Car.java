package com.yurii.pavlenko;

/**
 * Data model for a Car with an automated assembly chain.
 */
public class Car {
    public String carBrand;
    public String carModel;
    public int productionYear;

    /**
     * PRIMARY Constructor: The only one that actually sets the fields.
     */
    public Car(String brand, String model, int year) {
        this.carBrand = brand;
        this.carModel = model;
        this.productionYear = year;
    }

    /**
     * SECONDARY Constructor: Delegates to the primary one.
     * Sets year to 2024 by default.
     */
    public Car(String brand, String model) {
        this(brand, model, 2024); // Calling the 3-arg constructor
    }

    /**
     * TERTIARY Constructor: Delegates to the secondary one.
     * Sets brand and model to "Unknown".
     */
    public Car() {
        this("Unknown", "Unknown"); // Calling the 2-arg constructor
    }
}