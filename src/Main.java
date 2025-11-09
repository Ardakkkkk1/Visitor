import model.*;
import visitor.*;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<IVehicle> vehicles = List.of(
                new Car(),
                new Bike(),
                new Truck()
        );

        IVehicleVisitor priceCalculator = new PriceCalculator();
        IVehicleVisitor taxCalculator = new TaxCalculator();

        System.out.println("--- Vehicle Prices ---");
        vehicles.forEach(v -> v.accept(priceCalculator));

        System.out.println("\n--- Vehicle Taxes ---");
        vehicles.forEach(v -> v.accept(taxCalculator));
    }
}
