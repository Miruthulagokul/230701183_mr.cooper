package model;

import java.util.*;

public class Order {
    private int orderId;
    private int customerId;
    private List<Product> items;
    private String status; 
    private String paymentMethod;  // UPI, Credit Card, Debit Card
    private double totalAmount;
    private String deliveryAddress;  // Address for delivery
    private int paymentId;
    private int trackingId;

    // Constructor with address and payment method
    public Order(int orderId, int customerId, List<Product> items, String address, String method, double amount) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.items = items;
        this.deliveryAddress = address;
        this.paymentMethod = method;
        this.totalAmount = amount;
        this.status = "CREATED";
    }

    // Update order status
    public void updateStatus(String newStatus) {
        this.status = newStatus;
        System.out.println("Order #" + orderId + " status: " + newStatus);
    }

    // Cancel order and initiate refund
    public void cancelOrder() {
        status = "CANCELLED";
        System.out.println("Order #" + orderId + " cancelled. Refund initiated.");
    }

    // Validate delivery address
    public boolean isAddressValid() {
        return deliveryAddress != null && !deliveryAddress.isEmpty();
    }

    // Getters
    public int getOrderId() { return orderId; }
    public List<Product> getItems() { return items; }
    public String getStatus() { return status; }
    public String getPaymentMethod() { return paymentMethod; }
    public double getTotalAmount() { return totalAmount; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public int getCustomerId() { return customerId; }
}