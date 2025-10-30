package CarRentalSystem;

public class PremiumCar extends Car {

    public PremiumCar(String brand, String model, double pricePerDay) {
        super(brand, model, pricePerDay);
    }

    @Override
    public void showInfo() {
        System.out.println("Преміум: " + brand + " " + model + " - " + pricePerDay + " грн/день");
    }

    @Override
    public double getPrice(int days) {
        return pricePerDay * days;
    }
}

