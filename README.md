# E-Commerce System

Hey there! This is a Java-based online shopping system I built. It's like a mini Amazon where customers can buy stuff, sellers can sell their products, and delivery partners can handle shipping.

## What it does

Basically, it's a complete shopping experience:
- Browse products and add them to a cart
- Apply discount coupons to save money
- Pay using different methods (UPI, credit/debit cards)
- Track your orders from start to finish
- Cancel orders if you change your mind

## Who uses it

**For Customers:**
You can shop around, add items to your cart, use coupons like SAVE10 or FEST20, and track where your package is.

**For Sellers:**
Add your products, manage stock, update prices, and see how your sales are doing.

**For Delivery Partners:**
Pick up orders, update delivery status, and mark packages as delivered.

## How it's built

The code is organized into two main folders:

**model/** - These are the data classes that represent everything in the system:
- Product (with price, stock, category)
- Cart (shopping cart with items and totals)
- Order (customer orders with status tracking)
- Payment (handles money transactions)
- User, Customer, Seller, DeliveryPartner (different types of people using the system)

**service/** - These handle the business logic:
- OrderService (creates and manages orders)
- PaymentService (processes payments and refunds)

## Getting it running

You'll need Java 8 or newer installed.

1. Open a terminal and go to the project folder:
   ```
   cd ecommerce-system
   ```

2. Compile everything:
   ```
   javac Main.java model/*.java service/*.java
   ```

3. Run it:
   ```
   java Main
   ```

4. Choose what type of user you want to be (customer, seller, or delivery partner) and start using it!

## Sample products

The system comes with some example products already loaded:
- Watch ($1000, 6 in stock)
- Shoes ($1500, 10 in stock)
- Headphones ($800, 8 in stock)

## How shopping works

1. Pick what you want to buy
2. Add it to your cart
3. Maybe apply a coupon code
4. Enter your delivery address
5. Choose how to pay
6. Wait for it to arrive!

The system handles all the behind-the-scenes stuff like checking if items are in stock, calculating taxes (5%), adding shipping costs, and processing payments.

## Order status

Orders go through these stages:
- **CREATED** - Just placed
- **PAID** - Payment went through
- **SHIPPED** - On its way
- **DELIVERED** - Arrived!

If something goes wrong, you can cancel and get a refund.

## Tech stuff

- Written in Java
- Uses basic Java collections (ArrayList, HashMap)
- Gets user input with Scanner
- Object-oriented design

## Future ideas

If I keep working on this, I'd add:
- User accounts and login
- A database to save everything permanently
- Email notifications
- Product reviews
- Wishlists
- Better search features

