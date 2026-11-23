// halyna 23.11.26 - https://chatgpt.com/g/g-p-6afb2ce05b38819190c56f2f77f18efa-java/c/6b04639e-64cc-83eb-aaaa-dea83d3eea7c


public class Car {

    private String brand;
    private String model;
    private int year;
    private double price;
    private boolean available;

    public Car(String brand, String model, int year, double price, boolean available) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
        this.available = available;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        // brand nie moze byc pusty
        if(brand.isEmpty())
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        // model nie moze byc pusty
        this.model = model;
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
        return price;
    }

    public void setPrice(double price) {
        // cena nie może być mniejsza lub równa zero;
        //w przypadku nieprawidłowej wartości zgłoś IllegalArgumentException;
        //prawidłową wartość przypisz do pola.

        this.price = price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available  = available;
    }


}
