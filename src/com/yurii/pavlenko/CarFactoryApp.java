package com.yurii.pavlenko;

/**
 * Main application orchestrating the assembly process.
 */
public class CarFactoryApp {

    public static void main(String[] args) {
        CarFactoryService factory = new CarFactoryService();
        CarReporter reporter = new CarReporter();

        // Full configuration
        Car fullConfig = factory.assembleFull("Toyota", "Camry", 2022);

        // Brand and Model only (Year becomes 2024)
        Car modernConfig = factory.assembleModern("Tesla", "Model 3");

        // Complete defaults
        Car defaultUnit = factory.assembleDefault();

        System.out.println("[FACTORY]: Assembly complete. Verifying units...");

        // Verifying results
        reporter.printCarDetails(fullConfig);
        reporter.printCarDetails(modernConfig);
        reporter.printCarDetails(defaultUnit);
    }
}