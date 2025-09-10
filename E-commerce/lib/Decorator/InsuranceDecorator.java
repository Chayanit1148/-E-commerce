package lib.Decorator;

import lib.*;
import lib.shipment.Shipment;

public class InsuranceDecorator extends ShipmentDecorator{
    private final Order order;
    public InsuranceDecorator(Shipment warpped,Order order) {
        super(warpped);
        this.order = order;
    }
    @Override
    public String getInfo() {
        return super.getInfo()+" + Insurance";
    }
    @Override
    public double getCost(){
        return super.getCost()+(order.getTotalPrice()*0.10);
    }
    
    
}
