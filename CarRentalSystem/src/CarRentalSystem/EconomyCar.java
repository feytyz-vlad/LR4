package CarRentalSystem;

public class EconomyCar extends Car {

    public EconomyCar(String brand, String model, double pricePerDay) {
        super(brand, model, pricePerDay);
    }

    @Override
    public void showInfo() {
        System.out.println("Економ: " + brand + " " + model + " - " + pricePerDay + " грн/день");
    }

    @Override
    public double getPrice(int days) {
        return pricePerDay * days;
    }
}

