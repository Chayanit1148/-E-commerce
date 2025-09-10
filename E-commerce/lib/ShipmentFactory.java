package lib;
import lib.shipment.*;

public class ShipmentFactory {
    public Shipment createShipment(String type){
        if("Standard".equalsIgnoreCase(type)){
            return new StandardShipment();
        }   
        if("Express".equalsIgnoreCase(type)){
            return new ExpressShipment();
        }
        throw new IllegalArgumentException("Unknow Type");
    }
}
