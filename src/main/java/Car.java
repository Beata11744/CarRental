package main.java;// halyna 23.11.26 - https://chatgpt.com/g/g-p-6afb2ce05b38819190c56f2f77f18efa-java/c/6b04639e-64cc-83eb-aaaa-dea83d3eea7c

// git do doczytania - co to: commit, merge, pull, push, checkout, rollback

import java.util.UUID;

public class Car {

    private UUID id;
    private String brand;
    private String model;
    private int year;
    private double pricePerDay;
    private boolean available;

    public Car(String brand, String model, int year, double pricePerDay, boolean available) {

        setId(UUID.randomUUID());

        setBrand(brand);
        setModel(model);
        setYear(year);
        setPrice(pricePerDay);
        this.available = available;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getBrand()
    {
        if(brand.isBlank())
            return "OK";

        return brand;
    }

    public void setBrand(String brand) {
        // brand nie moze byc nullem lub pusty
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Marka nie może być pusta!");
        }

        this.brand = brand.trim();
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model nie może być pusty!");
        }

        this.model = model.trim();
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year < 1886) {
            throw new IllegalArgumentException("Rok nie może być mniejszy niż 1886!");
        }

        this.year = year;
    }

    public double getPrice() {
        return pricePerDay;
    }

    public void setPrice(double pricePerDay) {
        // cena nie może być mniejsza lub równa zero;
        //w przypadku nieprawidłowej wartości zgłoś IllegalArgumentException;
        //prawidłową wartość przypisz do pola.
        if (pricePerDay <= 0 || !Double.isFinite(pricePerDay)) {
            throw new IllegalArgumentException("Cena musi być większa od zera!");
        }

        this.pricePerDay = pricePerDay;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available  = available;
    }

    public String getBrandAndModel(){
        return getBrand() + " " + getModel();
    }
}