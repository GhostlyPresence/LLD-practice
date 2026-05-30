package order.manager.service;

import enums.PaymentMode;
import enums.Status;
import models.*;
import repository.OrderRepository;

import java.util.List;

public class OrderManagementService {
    private final OrderRepository orderRepository = OrderRepository.getInstance();

    public Order createOrder(User user, Restaurant restaurant, List<MenuItem> menuItems, PaymentMode paymentMode, OrderFactory orderFactory, double totalPrice){
        Order order =  orderFactory.createOrder(user,restaurant,menuItems,paymentMode,totalPrice);
        orderRepository.save(order);
        return order;
    }

    public void updateStatus(String orderId, Status status){
        orderRepository.findById(orderId).setStatus(status) ;
    }

    public void listOrders(String userId){
        System.out.println("===================Order History=====================");
        orderRepository.getAll().forEach(order -> {
            if(order.getUser().getUserId().equals(userId)){
                printOrder(order);
            }
        });
        System.out.println("=====================================================");

    }

    private void printOrder(Order order){
        System.out.println("\n========================================");
        System.out.println("Order ID: " + order.getOrderId());

        System.out.println("Items:");
        for (MenuItem item : order.getItems()) {
            System.out.println(" - " + item.getItemName() + " Price: ₹" + item.getPrice());
        }
        System.out.println("Total Price: ₹" + order.getTotalPrice());
        System.out.println("========================================");
    }

}
