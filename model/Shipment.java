package model;

public class Shipment {
    private int shipmentId;
    private int orderId;
    private String carrier;  // Delivery partner name
    private String status;  // SHIPPED, IN_TRANSIT, OUT_FOR_DELIVERY, DELIVERED
    private String estimatedDelivery;

    public Shipment(int shipmentId, int orderId, String carrier) {
        this.shipmentId = shipmentId;
        this.orderId = orderId;
        this.carrier = carrier;
        this.status = "SHIPPED";
    }

    // Update shipment status by delivery partner
    public void updateStatus(String newStatus) {
        this.status = newStatus;
        System.out.println("Shipment #" + shipmentId + " updated: " + newStatus);
    }

    // Display tracking information
    public void getTracking() {
        System.out.println("--- Tracking Information ---");
        System.out.println("Tracking ID: " + shipmentId);
        System.out.println("Order ID: " + orderId);
        System.out.println("Carrier: " + carrier);
        System.out.println("Status: " + status);
    }

    // Mark shipment as delivered
    public void markDelivered() {
        status = "DELIVERED";
        System.out.println("Order #" + orderId + " delivered successfully!");
    }

    // Getters
    public int getShipmentId() { return shipmentId; }
    public int getOrderId() { return orderId; }
    public String getStatus() { return status; }
    public String getCarrier() { return carrier; }
}