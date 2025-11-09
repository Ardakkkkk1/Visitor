package model;

import visitor.IVehicleVisitor;

public class Car implements IVehicle {
    @Override
    public void accept(IVehicleVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String getTypeName() {
        return "Car";
    }
}
