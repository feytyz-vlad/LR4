package CarRentalSystem;

public abstract class Car implements Rentable {
    protected String brand;
    protected String model;
    protected double pricePerDay;

    public Car(String brand, String model, double pricePerDay) {
        this.brand = brand;
        this.model = model;
        this.pricePerDay = pricePerDay;
    }
}
