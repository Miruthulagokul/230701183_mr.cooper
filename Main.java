import model.*;
import service.*;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Initialize products list and shopping cart
        List<Product> productList = new ArrayList<>();
        productList.add(new Product(101, "Watch", "Accessories", 1000, 6, 101));
        productList.add(new Product(102, "Shoes", "Footwear", 1500, 10, 101));
        productList.add(new Product(103, "Headphones", "Electronics", 800, 8, 101));
        Cart cart = new Cart(1, 1);

        // Initialize services for order and payment processing
        OrderService orderService = new OrderService();
        PaymentService paymentService = new PaymentService();

        // Available coupons for customers
        Map<String, Double> coupons = new LinkedHashMap<>();
        coupons.put("SAVE10", 10.0);
        coupons.put("FEST20", 20.0);
        coupons.put("NEW5", 5.0);

        // Track current order and shipment
        Order currentOrder = null;
        Payment currentPayment = null;
        Shipment shipment = null;

        int choice;
        int userType;

        // User type selection loop
        while (true) {
            System.out.println("\nSelect user type:");
            System.out.println("1. Customer");
            System.out.println("2. Seller");
            System.out.println("3. Delivery Partner");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            userType = sc.nextInt();
            sc.nextLine();

            if (userType == 4) {
                System.out.println("Exiting system.");
                break;
            }

            if (userType == 2) {
                // Seller menu only shows add product and view products
                do {
                    System.out.println("\n--- SELLER MENU ---");
                    System.out.println("1. Add Product");
                    System.out.println("2. View Products");
                    System.out.println("3. Back to User Select");
                    System.out.print("Enter choice: ");
                    choice = sc.nextInt();
                    sc.nextLine();

                    if (choice == 1) {
                        System.out.print("Enter Product ID: ");
                        int pid = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Category: ");
                        String category = sc.nextLine();
                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();
                        System.out.print("Enter Stock: ");
                        int stock = sc.nextInt();
                        Product p = new Product(pid, name, category, price, stock, 101);
                        productList.add(p);
                        System.out.println("Product Added!");
                    } else if (choice == 2) {
                        System.out.println("\n--- Product List ---");
                        if (productList.isEmpty()) {
                            System.out.println("No products available!");
                        } else {
                            for (Product prod : productList) {
                                System.out.println("ID: " + prod.getId() + " | " + prod.getName() + " | Price: " + prod.getPrice() + " | Stock: " + prod.getStock());
                            }
                        }
                    }
                } while (choice != 3);
                continue;
            }

            if (userType == 3) {
                // Delivery partner menu only updates shipment status
                do {
                    System.out.println("\n--- DELIVERY PARTNER MENU ---");
                    System.out.println("1. Update Shipment Status");
                    System.out.println("2. Back to User Select");
                    System.out.print("Enter choice: ");
                    choice = sc.nextInt();
                    sc.nextLine();

                    if (choice == 1) {
                        if (shipment == null) {
                            System.out.println("No active shipment to update!");
                        } else {
                            System.out.println("\n--- Update Shipment Status ---");
                            System.out.println("1. In Transit");
                            System.out.println("2. Out for Delivery");
                            System.out.println("3. Delivered");
                            System.out.print("Select status: ");
                            int statusChoice = sc.nextInt();
                            sc.nextLine();
                            if (statusChoice == 1) shipment.updateStatus("IN_TRANSIT");
                            else if (statusChoice == 2) shipment.updateStatus("OUT_FOR_DELIVERY");
                            else if (statusChoice == 3) {
                                shipment.updateStatus("DELIVERED");
                                if (currentOrder != null) currentOrder.updateStatus("DELIVERED");
                            }
                        }
                    }
                } while (choice != 2);
                continue;
            }

            if (userType == 1) {
                // Customer menu contains the remaining actions
                do {
                    System.out.println("\n====== CUSTOMER MENU ======");
                    System.out.println("1. View Products");
                    System.out.println("2. Add to Cart");
                    System.out.println("3. View Cart");
                    System.out.println("4. Place Order");
                    System.out.println("5. Make Payment");
                    System.out.println("6. Track Shipment");
                    System.out.println("7. Cancel Order");
                    System.out.println("8. Back to User Select");
                    System.out.print("Enter choice: ");
                    choice = sc.nextInt();
                    sc.nextLine();

                    switch (choice) {
                        case 1:
                            System.out.println("\n--- Product List ---");
                            if (productList.isEmpty()) {
                                System.out.println("No products available!");
                            } else {
                                for (Product prod : productList) {
                                    System.out.println("ID: " + prod.getId() + " | " + prod.getName() + " | Price: " + prod.getPrice() + " | Stock: " + prod.getStock());
                                }
                            }
                            break;
                        case 2:
                            System.out.print("Enter Product ID to add: ");
                            int id = sc.nextInt();
                            System.out.print("Enter quantity: ");
                            int quantity = sc.nextInt();
                            sc.nextLine();

                            if (quantity <= 0) {
                                System.out.println("Enter a valid quantity.");
                                break;
                            }

                            boolean found = false;
                            for (Product prod : productList) {
                                if (prod.getId() == id) {
                                    found = true;
                                    if (prod.isAvailable(quantity)) {
                                        prod.deductStock(quantity);
                                        cart.addItem(prod, quantity);
                                        System.out.println("Added " + quantity + " item(s) to cart!");
                                    } else {
                                        System.out.println("Only " + prod.getStock() + " item(s) available.");
                                    }
                                    break;
                                }
                            }
                            if (!found) System.out.println("Product not found!");
                            break;
                        case 3:
                            if (cart.getItems().isEmpty()) {
                                System.out.println("\nCart is Empty");
                            } else {
                                System.out.println("\n--- Cart Items ---");
                                for (Product item : cart.getItems()) {
                                    System.out.println("  " + item.getName() + " - Price: " + item.getPrice());
                                }
                                System.out.println("\n--- Cart Summary ---");
                                System.out.println("Subtotal: " + cart.getSubtotal());
                                System.out.println("Tax (5%): " + String.format("%.2f", cart.getTax()));
                                System.out.println("Shipping: " + String.format("%.2f", cart.getShipping()));
                                if (cart.getDiscount() > 0) {
                                    System.out.println("Discount: -" + String.format("%.2f", cart.getDiscount()));
                                }
                                System.out.println("Total: " + String.format("%.2f", cart.getTotalAmount()));
                                System.out.print("Apply coupon? (y/n): ");
                                String applyCoupon = sc.nextLine();
                                if (applyCoupon.equalsIgnoreCase("y")) {
                                    System.out.println("Available coupons:");
                                    for (Map.Entry<String, Double> coupon : coupons.entrySet()) {
                                        System.out.println("  " + coupon.getKey() + " - " + coupon.getValue() + "% off");
                                    }
                                    System.out.print("Enter coupon code: ");
                                    String couponCode = sc.nextLine().trim().toUpperCase();
                                    if (coupons.containsKey(couponCode)) {
                                        double percent = coupons.get(couponCode);
                                        double discountAmount = cart.getSubtotal() * percent / 100;
                                        cart.applyCoupon(discountAmount);
                                    } else {
                                        System.out.println("Invalid coupon code.");
                                    }
                                }
                            }
                            break;
                        case 4:
                            if (cart.getItems().isEmpty()) {
                                System.out.println("Cart is empty!");
                                break;
                            }
                            System.out.print("Enter delivery address: ");
                            String address = sc.nextLine();
                            currentOrder = orderService.createOrder(1, cart, address, "UPI");
                            if (currentOrder != null) {
                                System.out.println("Order created! ID: " + currentOrder.getOrderId());
                                System.out.println("Total: " + String.format("%.2f", currentOrder.getTotalAmount()));
                                System.out.println("Address: " + address);
                                cart.clearCart();
                            }
                            break;
                        case 5:
                            if (currentOrder == null) {
                                System.out.println("No order! Place order first.");
                                break;
                            }
                            System.out.println("\n--- Payment Methods ---");
                            System.out.println("1. UPI");
                            System.out.println("2. Credit Card");
                            System.out.println("3. Debit Card");
                            System.out.print("Select method: ");
                            int paymentChoice = sc.nextInt();
                            sc.nextLine();
                            String method = "";
                            if (paymentChoice == 1) method = "UPI";
                            else if (paymentChoice == 2) method = "Credit Card";
                            else if (paymentChoice == 3) method = "Debit Card";
                            else method = "UPI";
                            currentPayment = paymentService.makePayment(currentOrder, method);
                            if (currentPayment.getStatus().equals("SUCCESS")) {
                                System.out.println("Payment successful!");
                                shipment = new Shipment(1, currentOrder.getOrderId(), "Delivery Partner");
                                shipment.updateStatus("SHIPPED");
                            }
                            break;
                        case 6:
                            if (shipment == null) {
                                System.out.println("No shipment yet!");
                                break;
                            }
                            shipment.getTracking();
                            break;
                        case 7:
                            if (currentOrder == null) {
                                System.out.println("No order to cancel!");
                                break;
                            }
                            if (currentOrder.getStatus().equals("SHIPPED") || currentOrder.getStatus().equals("DELIVERED")) {
                                System.out.println("Cannot cancel after shipment!");
                                break;
                            }
                            orderService.cancelOrder(currentOrder);
                            if (currentPayment != null) {
                                paymentService.refundPayment(currentPayment, currentOrder);
                            }
                            break;
                    }
                } while (choice != 8);
            }
        }

        sc.close();
    }
}
