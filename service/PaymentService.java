package service;

import model.*;

public class PaymentService {
    private int paymentCounter = 1;

    // Process payment with selected method
    public Payment makePayment(Order order, String paymentMethod) {
        // Create payment transaction
        Payment payment = new Payment(paymentCounter++, order.getOrderId(), paymentMethod, order.getTotalAmount());
        
        // Process payment
        boolean paymentSuccess = payment.processPayment();
        
        if (paymentSuccess) {
            // Mark order as paid after successful payment
            order.updateStatus("PAID");
        } else {
            // If payment fails, allow retry
            payment.retryPayment();
        }
        
        return payment;
    }

    // Initiate refund for cancelled orders
    public void refundPayment(Payment payment, Order order) {
        // Only refund if order is cancelled before shipping
        if (order.getStatus().equals("CANCELLED") || !order.getStatus().equals("SHIPPED")) {
            payment.refund();
            System.out.println("Full refund of ₹" + payment.getAmount() + " initiated for order #" + order.getOrderId());
        }
    }
}