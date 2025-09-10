package lib;

import java.util.ArrayList;
import lib.Observer.OrderObserver;

public class OrderProcessor {
    ArrayList<OrderObserver> observers = new ArrayList<>();
    public void register(OrderObserver observer){
        observers.add(observer);
    }
    public void unregister(OrderObserver observer){
        observers.remove(observer);
    }
    public void processOrder(Order order){
        for(int i=0 ;i<observers.size();i++){
            observers.get(i).update(order);
        }
    }
}
