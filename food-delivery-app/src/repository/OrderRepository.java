package repository;

import lombok.Getter;
import models.Order;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class OrderRepository {
    private final ConcurrentHashMap<String, Order> orders = new ConcurrentHashMap<>();
    @Getter
    private static final OrderRepository instance = new OrderRepository();

    private OrderRepository() { }

    public void save(Order order) {
        orders.put(order.getOrderId(), order);
    }

    public Order findById(String orderId) {
        return orders.get(orderId);
    }

    public void deleteById(String orderId) {
        orders.remove(orderId);
    }

    public List<Order> getAll() {
        return new ArrayList<>(orders.values());
    }
}
