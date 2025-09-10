package lib.Decorator;

import lib.ShipmentDecorator;
import lib.shipment.Shipment;

public class GiftWrapDecorator extends ShipmentDecorator{

    public GiftWrapDecorator(Shipment warpped) {
        super(warpped);
    }
    @Override
    public String getInfo() {
        return super.getInfo()+" + Gift Wrapped";
    }
    @Override
    public double getCost(){
        return super.getCost()+ 50;
    }
    
}
