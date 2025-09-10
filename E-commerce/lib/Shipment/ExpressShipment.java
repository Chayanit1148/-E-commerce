package lib.shipment;

public class ExpressShipment implements Shipment{
    private String Info = "Express Delivery";
    private static double Cost;
    public ExpressShipment(double Cost){
        ExpressShipment.Cost = Cost;
    }
    public ExpressShipment(){}

    @Override
    public String getInfo() {
        return Info;
    }

    @Override
    public double getCost() {
        return Cost;
    }
    
}
