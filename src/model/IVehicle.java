package model;

import visitor.IVehicleVisitor;

public interface IVehicle {
    void accept(IVehicleVisitor visitor);
    String getTypeName();
}
