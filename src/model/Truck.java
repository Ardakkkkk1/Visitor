package model;

import visitor.IVehicleVisitor;

public class Truck implements IVehicle {
    @Override
    public void accept(IVehicleVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String getTypeName() {
        return "Truck";
    }
}
