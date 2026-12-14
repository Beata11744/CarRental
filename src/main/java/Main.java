package main.java;

import java.util.UUID;

public class Main {

    public static void main(String[] args) {

        // na kolejny raz 3
        // 30.11.06: https://chatgpt.com/c/6b0d9ab6-c2a4-83eb-a9e8-3873521722c2

        CarManager carManager = new CarManager();

        carManager.addCar("Toyota", "Corolla", 2022, 150.0, true);
        carManager.addCar("BMW", "320d", 2021, 250.0, true);
        carManager.addCar("Audi", "A4", 2023, 280.0, false);
        carManager.addCar("Toyota", "SrolollaCorolla", 2022, 150.0, true);

//        Car car = carManager.findCarByModel("Corolla");
//        Car foundCar = carManager.findCarById(car.getId());
//
//        if (foundCar != null) {
//            System.out.println("Znaleziono samochód:");
//            System.out.println(foundCar.getBrand() + " " + foundCar.getModel());
//        } else {
//            System.out.println("Nie znaleziono samochodu.");
//        }

        // Pobieramy samochód, który chcemy zaktualizować.
        Car car = carManager.findCarByModel("Corolla");

        if (car != null) {

            UUID id = UUID.randomUUID();

            // Aktualizujemy dane samochodu.
            boolean updated = carManager.updateCar(
                    id,
                    "Toyota",
                    "Corolla Hybrid",
                    2024,
                    200.0
            );

            if (updated) {
                System.out.println("Samochód został zaktualizowany!");
            } else {
                System.out.println("Nie udało się zaktualizować samochodu.");
            }
        }

    }
}