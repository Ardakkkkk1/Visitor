package visitor;

import constants.AppConstants;
import constants.Messages;
import model.*;

public class PriceCalculator implements IVehicleVisitor {

    @Override
    public void visit(Car car) {
        System.out.printf(Messages.PRICE_MESSAGE + "%n", car.getTypeName(), AppConstants.BASE_PRICE_CAR);
    }

    @Override
    public void visit(Bike bike) {
        System.out.printf(Messages.PRICE_MESSAGE + "%n", bike.getTypeName(), AppConstants.BASE_PRICE_BIKE);
    }

    @Override
    public void visit(Truck truck) {
        System.out.printf(Messages.PRICE_MESSAGE + "%n", truck.getTypeName(), AppConstants.BASE_PRICE_TRUCK);
    }
}
