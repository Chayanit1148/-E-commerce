package lib;
import lib.discount.*;

public class OrderCalculator {
    /**
     * Method สำหรับนำOrderที่ใส่ไว้ไปคำนวณทั้งหมด
     * @param order Orderที่มีท้ังหมด
     * @param strategy ส่วนลดแบบไหน
     * @return
     */
    public double calculateFinalPrice(Order order, DiscountStrategy strategy){ 
        return strategy.applyDiscount(order);
    }
}
