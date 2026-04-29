package model;

public class Seller extends User {
    private String storeName;
    private double rating;
    private int totalProducts;
    private double totalRevenue;

    public Seller(String username, int userID, String email, String password, String storeName) {
        super(username, userID, email, password);
        this.storeName = storeName;
        this.rating = 0.0;
        this.totalProducts = 0;
        this.totalRevenue = 0.0;
    }

    @Override
    public void displayUserType() {
        System.out.println("User Type: SELLER");
        System.out.println("Store: " + storeName + " | Owner: " + username + " | Rating: " + rating + "⭐");
    }

    public void addProduct(String productName, double price) {
        totalProducts++;
        System.out.println("Product '" + productName + "' added to store " + storeName);
    }

    public void updateRevenue(double amount) {
        totalRevenue += amount;
        System.out.println("Revenue updated. Total: ₹" + totalRevenue);
    }

    public void updateRating(double newRating) {
        this.rating = newRating;
        System.out.println("Store rating updated to: " + rating + "⭐");
    }

    public String getStoreName() { return storeName; }
    public double getRating() { return rating; }
    public int getTotalProducts() { return totalProducts; }
    public double getTotalRevenue() { return totalRevenue; }

    public void viewStoreAnalytics() {
        System.out.println("Store: " + storeName + " | Products: " + totalProducts 
            + " | Revenue: ₹" + totalRevenue + " | Rating: " + rating + "⭐");
    }
}
