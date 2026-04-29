package model;

public class Product{
    private int productId;
    private String name;
    private String category;
    private double price;
    private int stock;
    private int sellerId;

    public Product(int id, String name, String category, double price, int stock, int sellerId) {
        this.productId = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.sellerId = sellerId;
    }

    // Update stock by quantity (can be positive or negative)
    public void updateStock(int qty) {
        stock += qty;
    }

    // Check if product is available in requested quantity
    public boolean isAvailable(int qty) {
        return stock >= qty;
    }

    // Deduct stock when order is placed
    public void deductStock(int qty) {
        if (isAvailable(qty)) {
            stock -= qty;
        }
    }

    public void applyDiscount(double percent) {
        price -= price * percent / 100;
    }

    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public String getName() { return name; }
    public int getId() { return productId; }

    public void getDetails(){
        System.out.println("productId :" + productId );
        System.out.println("product name :" + name );
        System.out.println("category :" +  category);
        System.out.println("price :" + price);
        System.out.println("productId :" + productId );
    }
}