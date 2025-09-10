package lib;

import java.util.List;

public record Order(String orderId, List<Product> products, String customerEmail) {
    public double getTotalPrice() {
        double sum=0;
        for(int i=0;i< products.size();i++){
            sum += products.get(i).price();
        }
        return sum;
    }
}
