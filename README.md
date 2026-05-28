# Supermarket Self-Checkout System

A Java console-based self-checkout application simulating a real supermarket checkout experience. Customers can scan items by barcode, apply voucher codes, and receive a detailed receipt with tax and discount calculations.

## Features

- **Barcode scanning** — Scan items by entering their barcode; items are added to the cart with quantity tracking
- **Product catalogue** — Pre-loaded with 10 common grocery items
- **Voucher system** — Apply promo codes (`SAVE10`, `SAVE5`, `WELCOME`) for percentage discounts
- **Loyalty discount** — Automatic 5% discount on subtotals over RM200
- **Tax calculation** — 6% SST (Sales & Service Tax) applied after discounts
- **Itemized receipt** — Prints a full receipt showing line items, subtotals, discounts, tax, and total

## Project Structure

```
SupermarketCheckout/
├── Cart.java           # Cart logic: scanning, display, vouchers, billing, receipt
├── Product.java        # Product model (barcode, name, price)
├── SelfCheckoutApp.java # Main driver: catalogue setup, user interaction loop
└── README.md           # This file
```

## Prerequisites

- Java Development Kit (JDK) 8 or later

## How to Run

1. **Compile** the Java files:
   ```bash
   javac Cart.java Product.java SelfCheckoutApp.java
   ```

2. **Run** the application:
   ```bash
   java SelfCheckoutApp
   ```

3. **Use** the self-checkout:
   - Enter a barcode (e.g., `001` for Fresh Milk) to scan an item
   - Type `done` to finish scanning and proceed to checkout
   - Enter a voucher code or press Enter to skip
   - View your detailed receipt

### Product Barcodes

| Code | Item            | Price  |
|------|-----------------|--------|
| 001  | Fresh Milk      | RM6.50 |
| 002  | Wholemeal Bread | RM3.50 |
| 003  | Eggs (10 pcs)   | RM12.00|
| 004  | Rice (5kg)      | RM15.00|
| 005  | Cooking Oil     | RM8.50 |
| 006  | Sugar (1kg)     | RM4.00 |
| 007  | Ground Coffee   | RM25.00|
| 008  | Cream Crackers  | RM5.50 |
| 009  | Mineral Water   | RM3.00 |
| 010  | Chocolate Bar   | RM7.50 |

### Voucher Codes

| Code      | Discount |
|-----------|----------|
| `SAVE10`  | 10% off  |
| `SAVE5`   | 5% off   |
| `WELCOME` | 15% off  |
