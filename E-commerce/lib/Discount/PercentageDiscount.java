package lib.discount;

import lib.Order;

public class PercentageDiscount implements DiscountStrategy{
    private double percent;
    public PercentageDiscount(double percent){
        this.percent = 1-(percent/100);
    }
    @Override
    public double applyDiscount(Order order) {
        return order.getTotalPrice()*percent;
    }
    
}
