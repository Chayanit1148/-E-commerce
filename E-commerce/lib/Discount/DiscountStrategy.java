package lib.discount;

import lib.Order;

public interface DiscountStrategy {
    double applyDiscount(Order order);
}