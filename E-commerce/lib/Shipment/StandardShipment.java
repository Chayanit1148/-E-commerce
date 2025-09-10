package lib.shipment;

public class StandardShipment implements Shipment{
    private String Info = "Standard Delivery";
    private static double Cost;
    public  StandardShipment(double Cost){
        StandardShipment.Cost = Cost;
    }
    public  StandardShipment(){}

    @Override
    public String getInfo() {
        return Info;
    }

    @Override
    public double getCost() {
        return Cost;
    }
}
