package model;

public class DeliveryPatner extends User {
    private String status;

    public DeliveryPatner(String username, int userID, String email, String password) {
        super(username, userID, email, password);
        this.status = "AVAILABLE";
    }

    @Override
    public void displayUserType() {
        System.out.println("User Type: DELIVERY PARTNER");
        System.out.println("Partner: " + username + " | Status: " + status);
    }

    public void updateStatus(String status) {
        this.status = status;
        System.out.println("Delivery Partner " + username + " status updated to: " + status);
    }

    public String getStatus() { return status; }
}
