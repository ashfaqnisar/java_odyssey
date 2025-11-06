package io.github.ashfaqnisar.javaodyssey.orders;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.ArrayList;

@Service
public class OrderService {
    public List<Order> getOrders() {
        List<Order> orders = new ArrayList<>();
        orders.add(new Order(1, "Order 1", 100));
        orders.add(new Order(2, "Order 2", 200));
        orders.add(new Order(3, "Order 3", 300));
        orders.add(new Order(4, "Order 4", 400));
        
        return orders;
    }
}
