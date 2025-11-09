package visitor;

import constants.AppConstants;
import constants.Messages;
import model.*;

public class TaxCalculator implements IVehicleVisitor {

    @Override
    public void visit(Car car) {
        float tax = AppConstants.BASE_PRICE_CAR * AppConstants.TAX_RATE_CAR;
        System.out.printf(Messages.TAX_MESSAGE + "%n", car.getTypeName(), tax);
    }

    @Override
    public void visit(Bike bike) {
        float tax = AppConstants.BASE_PRICE_BIKE * AppConstants.TAX_RATE_BIKE;
        System.out.printf(Messages.TAX_MESSAGE + "%n", bike.getTypeName(), tax);
    }

    @Override
    public void visit(Truck truck) {
        float tax = AppConstants.BASE_PRICE_TRUCK * AppConstants.TAX_RATE_TRUCK;
        System.out.printf(Messages.TAX_MESSAGE + "%n", truck.getTypeName(), tax);
    }
}
