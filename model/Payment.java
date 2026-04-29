package model;

public class Payment {
    private int paymentId;
    private int orderId;
    private String method;  // UPI, Credit Card, Debit Card
    private double amount;
    private String status;  // PENDING, SUCCESS, FAILED, REFUNDED
    private int retryCount = 0;  // Track payment retry attempts

    public Payment(int paymentId, int orderId, String method, double amount) {
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.method = method;
        this.amount = amount;
        this.status = "PENDING";
    }

    // Process payment with success/failure simulation
    public boolean processPayment() {
        // Simulate payment processing
        System.out.println("Processing payment of ₹" + amount + " via " + method);
        
        // For demo: assume payment succeeds
        status = "SUCCESS";
        System.out.println("Payment " + status + "!");
        return true;
    }

    // Handle payment failure and retry
    public boolean retryPayment() {
        if (retryCount < 3) {  // Allow max 3 retries
            retryCount++;
            System.out.println("Retrying payment... Attempt " + retryCount);
            return processPayment();
        }
        status = "FAILED";
        System.out.println("Payment failed after 3 attempts. Please try different method.");
        return false;
    }

    // Refund payment
    public void refund() {
        if (status.equals("SUCCESS")) {
            status = "REFUNDED";
            System.out.println("Refund of ₹" + amount + " initiated for order #" + orderId);
        }
    }

    // Getters
    public int getPaymentId() { return paymentId; }
    public String getStatus() { return status; }
    public String getMethod() { return method; }
    public double getAmount() { return amount; }
}
