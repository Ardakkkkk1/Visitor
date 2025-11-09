package visitor;

import model.Car;
import model.Bike;
import model.Truck;

public interface IVehicleVisitor {
    void visit(Car car);
    void visit(Bike bike);
    void visit(Truck truck);
}
