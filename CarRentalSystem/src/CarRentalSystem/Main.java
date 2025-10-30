package CarRentalSystem;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Car> cars = new ArrayList<>();

        cars.add(new EconomyCar("Renault", "Logan", 600));
        cars.add(new EconomyCar("Hyundai", "Accent", 650));
        cars.add(new EconomyCar("Skoda", "Rapid", 700));

        cars.add(new ComfortCar("Toyota", "Corolla", 1000));
        cars.add(new ComfortCar("Volkswagen", "Passat", 1100));

        cars.add(new PremiumCar("BMW", "5-Series", 2000));
        cars.add(new PremiumCar("Mercedes", "E-Class", 2200));
        cars.add(new PremiumCar("Audi", "A6", 2100));

        System.out.println("Список автомобілів для прокату:\n");
        for (Car car : cars) {
            car.showInfo();
        }
    }
}