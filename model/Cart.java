package model;

import java.util.*;

public class Cart {
    private int cartId;
    private int customerId;
    private List<Product> items = new ArrayList<>();
    private double subtotal = 0;  // Base price of items
    private double tax = 0;  // 5% tax
    private double shipping = 0;  // Shipping charges
    private double discount = 0;  // Coupon discount
    private double totalAmount = 0;  // Final total

    public Cart(int cartId, int customerId) {
        this.cartId = cartId;
        this.customerId = customerId;
    }

    // Add one item to cart and recalculate totals
    public void addItem(Product p) {
        items.add(p);
        subtotal += p.getPrice();
        calculateTotals();
    }

    // Add multiple quantities of the same item to cart
    public void addItem(Product p, int quantity) {
        for (int i = 0; i < quantity; i++) {
            addItem(p);
        }
    }

    // Remove item from cart and recalculate totals
    public void removeItem(Product p) {
        items.remove(p);
        subtotal -= p.getPrice();
        calculateTotals();
    }

    // Clear all items from cart
    public void clearCart() {
        items.clear();
        subtotal = 0;
        tax = 0;
        shipping = 0;
        discount = 0;
        totalAmount = 0;
    }

    // Apply coupon discount
    public void applyCoupon(double discountAmount) {
        this.discount = discountAmount;
        calculateTotals();
        System.out.println("Coupon applied! Discount: ₹" + discount);
    }

    // Calculate tax (5%), shipping (free if > 1000, else 50), and total
    private void calculateTotals() {
        this.tax = subtotal * 0.05;  // 5% tax
        this.shipping = subtotal >= 1000 ? 0 : 50;  // Free shipping if >= 1000
        this.totalAmount = subtotal + tax + shipping - discount;
    }

    public List<Product> getItems() { return items; }
    public double getTotalAmount() { return totalAmount; }
    public double getSubtotal() { return subtotal; }
    public double getTax() { return tax; }
    public double getShipping() { return shipping; }
    public double getDiscount() { return discount; }
}