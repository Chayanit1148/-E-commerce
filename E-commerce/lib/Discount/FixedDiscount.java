package lib.discount;

import lib.Order;

public class FixedDiscount implements DiscountStrategy{
    private double Fixedis;
    public FixedDiscount (double price){
        Fixedis = price;
    }
    public double applyDiscount(Order order) {
        double sum = order.getTotalPrice();
        if(sum-Fixedis >= 0){
            return sum-Fixedis;
        }
        return 0;
    }
    
}
