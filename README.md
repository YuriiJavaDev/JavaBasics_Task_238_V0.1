# Car Factory: Smart Assembly Line (JavaBasics_Task_238_V0.1)

## 📖 Description
In industrial software design, DRY (Don't Repeat Yourself) is a critical principle. This project demonstrates **Constructor Chaining** in Java. By using the `this()` keyword, we link multiple constructors together. The "simple" constructors delegate their work to more "complex" ones, passing default values along the chain. This ensures that the core initialization logic resides in a single location, making the code robust and easy to maintain.

## 📋 Requirements Compliance
- **Constructor Chaining**: Implemented a 3-step chain using `this()`.
- **Default State Management**: Handled "Unknown" and "2024" as fallback values.
- **State Integrity**: All fields are initialized through a single primary constructor.
- **Architectural Separation**: Cleanly divided into Model, Service, and Reporter layers.
- **Naming Conventions**: Followed PascalCase for classes and camelCase for methods.

## 🚀 Architectural Stack
- Java 8+ (Constructor Chaining, 'this()' keyword, SRP)

## 🏗️ Implementation Details
- **Car**: The Model. Contains the logic for the assembly chain.
- **CarFactoryService**: The Logic. Acts as the automated assembly line.
- **CarReporter**: The View. Responsible for quality control and output.
- **CarFactoryApp**: The Orchestrator. Executes the assembly of three different configurations.

## 📋 Expected result
```text
[FACTORY]: Assembly complete. Verifying units...
Toyota Camry 2022
Tesla Model 3 2024
Unknown Unknown 2024
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_238/
                ├── src/
                │   └── com/
                │       └── yurii/
                │           └── pavlenko/
                │               ├── Car.java
                │               ├── CarFactoryService.java
                │               ├── CarReporter.java
                │               └── CarFactoryApp.java
                └── README.md

Code
```java
package com.yurii.pavlenko;

public class CarFactoryApp {

    public static void main(String[] args) {
        CarFactoryService factory = new CarFactoryService();
        CarReporter reporter = new CarReporter();

        Car fullConfig = factory.assembleFull("Toyota", "Camry", 2022);
        Car modernConfig = factory.assembleModern("Tesla", "Model 3");
        Car defaultUnit = factory.assembleDefault();

        System.out.println("[FACTORY]: Assembly complete. Verifying units...");

        reporter.printCarDetails(fullConfig);
        reporter.printCarDetails(modernConfig);
        reporter.printCarDetails(defaultUnit);
    }
}
```
```java
package com.yurii.pavlenko;

public class Car {
    public String carBrand;
    public String carModel;
    public int productionYear;

    public Car(String brand, String model, int year) {
        this.carBrand = brand;
        this.carModel = model;
        this.productionYear = year;
    }

    public Car(String brand, String model) {
        this(brand, model, 2024);
    }

    public Car() {
        this("Unknown", "Unknown");
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
