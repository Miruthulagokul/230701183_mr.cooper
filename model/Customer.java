package model;

public class Customer extends User {
    private String address;
    private String phone;
    private double totalSpent;

    public Customer(String username, int userID, String email, String password, String address, String phone) {
        super(username, userID, email, password);
        this.address = address;
        this.phone = phone;
        this.totalSpent = 0.0;
    }

    @Override
    public void displayUserType() {
        System.out.println("User Type: CUSTOMER");
        System.out.println("Name: " + username + " | Email: " + email + " | Address: " + address);
    }

    public void addOrder(double amount) {
        totalSpent += amount;
        System.out.println("Order added. Total spent: ₹" + totalSpent);
    }

    public void viewOrderHistory() {
        System.out.println("Customer " + username + " - Total Spent: ₹" + totalSpent);
    }

    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public double getTotalSpent() { return totalSpent; }

    public void updateAddress(String address) {
        this.address = address;
        System.out.println("Address Updated!");
    }
}
