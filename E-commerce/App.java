import java.util.ArrayList;
import java.util.List;

import lib.*;
import lib.Decorator.*;
import lib.Observer.*;
import lib.discount.*;
import lib.shipment.*;

public class App {
    private static int passedCount = 0;
    private static int failedCount = 0;

    private static void check(String testName, boolean condition) {
        if (condition) {
            System.out.println("PASSED: " + testName);
            passedCount++;
        } else {
            System.out.println("FAILED: " + testName);
            failedCount++;
        }
    }

    public static void main(String[] args) {
        System.out.println("---------------------------------------------------");
        List<Product> listOrder = new ArrayList<>();
        listOrder.add(new Product("1", "apple", 10));
        listOrder.add(new Product("2", "orange", 20));
        listOrder.add(new Product("3", "milk", 30));
        listOrder.add(new Product("4", "snack", 40));
        listOrder.add(new Product("5", "candy", 50));
        Order order1 = new Order("1", listOrder, "Sam@gmail.com");
        check("OrderTotal", order1.getTotalPrice()==150);

        OrderCalculator OrderCal = new OrderCalculator();
        DiscountStrategy D1 = new FixedDiscount(50);
        DiscountStrategy D2 = new PercentageDiscount(10);
        check("OrderFixed", OrderCal.calculateFinalPrice(order1, D1)==100);
        check("OrderPercent", OrderCal.calculateFinalPrice(order1, D2)==135);

        ShipmentFactory Factory1 = new ShipmentFactory();
        new ExpressShipment(50);
        new StandardShipment(35);

        Shipment shipment1 = Factory1.createShipment("Express");
        check("shipmentExpress", shipment1.getInfo().equals("Express Delivery")&& shipment1.getCost() == 50);
        Shipment GiftWrap = new GiftWrapDecorator(shipment1);
        check("shipmentExpress + GiftWarp", GiftWrap.getInfo().equals("Express Delivery + Gift Wrapped")&& GiftWrap.getCost() == 100);
        
        Shipment shipment2 = Factory1.createShipment("Standard");
        check("shipmentStandard", shipment2.getInfo().equals("Standard Delivery")&& shipment2.getCost() == 35);
        Shipment Insurance = new InsuranceDecorator(shipment2,order1);
        check("shipmentExpress + Insurance", Insurance.getInfo().equals("Standard Delivery + Insurance")&& Insurance.getCost() == 50);
        

        check("Summation = 150", OrderCal.calculateFinalPrice(order1, D1) + Insurance.getCost()==150);
        System.err.println("\nSummation = "+(OrderCal.calculateFinalPrice(order1, D1) + Insurance.getCost())+"\n");
        System.out.println("---------------------------------------------------");
        OrderProcessor orderProcessor = new OrderProcessor();
        OrderObserver observer1 = new EmailService();
        OrderObserver observer2 = new InventoryService();
        orderProcessor.register(observer1);
        orderProcessor.register(observer2);
        orderProcessor.processOrder(order1);
        orderProcessor.unregister(observer2);
        System.out.println("---------------------------------------------------");
        orderProcessor.processOrder(order1);
        System.out.println("---------------------------------------------------");

        System.out.println("passedCount = "+ passedCount);
        System.out.println("failedCount = "+ failedCount);
    }
}
