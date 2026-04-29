package service;

import model.*;
import java.util.*;

public class OrderService {
    private int orderCounter = 1;

    // Validates inventory and delivery address
    public Order createOrder(int customerId, Cart cart, String address, String paymentMethod) {
        // Validate address
        if (address == null || address.isEmpty()) {
            System.out.println("Error: Invalid delivery address!");
            return null;
        }

        // Create order with address and payment method
        Order order = new Order(orderCounter++, customerId, new ArrayList<>(cart.getItems()), 
                                address, paymentMethod, cart.getTotalAmount());

        // Inventory already reserved in cart during add-to-cart

        order.updateStatus("CREATED");
        System.out.println("Order #" + order.getOrderId() + " created successfully!");
        return order;
    }

    // Update order status after payment
    public void markOrderAsPaid(Order order) {
        order.updateStatus("PAID");
    }

    // Cancel order and restore inventory
    public void cancelOrder(Order order) {
        order.cancelOrder();
        // Restore inventory when order is cancelled
        for (Product p : order.getItems()) {
            p.updateStock(1);
        }
    }
}