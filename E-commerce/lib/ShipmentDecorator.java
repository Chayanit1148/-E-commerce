package lib;

import lib.shipment.Shipment;

public abstract class ShipmentDecorator implements Shipment{
    protected Shipment warppedShipment;
    public ShipmentDecorator(Shipment warpped){
        this.warppedShipment = warpped;
    }
    @Override
    public String getInfo() {
        return warppedShipment.getInfo();
    }
    @Override
    public double getCost() {
        return warppedShipment.getCost();
    }
    
}
