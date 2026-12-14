
package main.java;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Klasa odpowiedzialna za zarządzanie samochodami w wypożyczalni.
 */
public class CarManager {
    /**
     * Lista przechowująca samochody dostępne w systemie.
     */
    private final List<Car> cars = new ArrayList<>();

    /**
     * Dodaje samochód do listy i przypisuje mu unikalne ID.
     *
     * @param brand marka samochodu
     * @param model model samochodu
     * @param year rok produkcji
     * @param price cena za dzień
     * @param available dostępność samochodu
     */
    public void addCar(String brand, String model,
                       int year, double price, boolean available) {

        Car car = new Car(brand, model, year, price, available);

        cars.add(car);
    }


    /**
     * Wyświetla wszystkie samochody zapisane w systemie.
     */
    public void displayCars() {

        // Sprawdzamy, czy lista samochodów jest pusta.
        if (cars.isEmpty()) {
            System.out.println("Brak samochodów w wypożyczalni.");
            return;
        }

        // Przechodzimy przez wszystkie samochody na liście.
        for (Car car : cars) {
            System.out.println("-------------------------");
            System.out.println("Marka: " + car.getBrand());
            System.out.println("Model: " + car.getModel());
            System.out.println("Rok: " + car.getYear());
            System.out.println("Cena za dzień: " + car.getPrice());
            System.out.println("Dostępny: " + (car.isAvailable() ? "Tak" : "Nie"));
        }
    }


    /**
     * Wyszukuje samochód na podstawie modelu.
     *
     * @param model model samochodu, którego szukamy
     * @return znaleziony samochód lub null, jeśli nie istnieje
     */
    public Car findCarByModel(String model) {

        // Przechodzimy przez wszystkie samochody na liście.
        for (Car car : cars) {

            // Porównujemy modele bez rozróżniania wielkości liter.
            if (car.getModel().equalsIgnoreCase(model)) {
                return car;
            }
        }

        // Jeśli nie znaleziono samochodu, zwracamy null.
        return null;
    }

    /**
     * Wyszukuje samochód na podstawie modelu.
     *
     * @param model model samochodu, którego szukamy
     * @return znalezione samochody lub null, jeśli nie istnieją
     */
    public List<Car> findCarsByModel(String model) {

        List<Car> newCars = new ArrayList<>();

        // Przechodzimy przez wszystkie samochody na liście.
        for (Car car : cars) {

            // Porównujemy modele bez rozróżniania wielkości liter.
            if (car.getModel().equalsIgnoreCase(model)) {
                newCars.add(car);
            }
        }

        // Jeśli znalazło samochód to zwraca listę
        if(!newCars.isEmpty())
            return newCars;

        // Jeśli nie znaleziono samochodu, zwracamy null.
        return null;
    }

    public Car findCarById(UUID id) {
        if (id == null)
            return null;

        for(Car car : cars)
        {
            if(car.getId().equals(id))
                return car;
        }

        return null;
    }


    /**
     * Aktualizuje dane samochodu na podstawie jego identyfikatora.
     *
     * @param id identyfikator samochodu
     * @param brand nowa marka samochodu
     * @param model nowy model samochodu
     * @param year nowy rok produkcji
     * @param price nowa cena za dzień
     * @return true, jeśli aktualizacja się powiodła, w przeciwnym razie false
     */
    public boolean updateCar(UUID id, String brand, String model,
                             int year, double price) {

        // Wyszukujemy samochód na podstawie UUID.
        Car car = findCarById(id);

        // Sprawdzamy, czy samochód istnieje.
        if (car == null) {
            return false;
        }

        // Aktualizujemy dane za pomocą setterów.
        car.setBrand(brand);
        car.setModel(model);
        car.setYear(year);
        car.setPrice(price);

        return true;
    }

    /**
     * Usuwa samochód z listy na podstawie jego identyfikatora.
     *
     * @param id identyfikator samochodu przeznaczonego do usunięcia
     * @return true, jeśli samochód został usunięty, w przeciwnym razie false
     */
    public boolean deleteCar(UUID id) {

        // Sprawdzamy, czy przekazany identyfikator nie jest pusty.
        if (id == null) {
            return false;
        }

        // Wyszukujemy samochód na podstawie UUID.
        Car car = findCarById(id);

        // Sprawdzamy, czy samochód istnieje.
        if (car == null) {
            return false;
        }

        // Usuwamy samochód z listy.
        return cars.remove(car);
    }
}