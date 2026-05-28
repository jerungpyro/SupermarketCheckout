import java.text.DecimalFormat;

public class Cart {
    private Product[] items;
    private int[] quantities;
    private int itemCount;
    private String appliedVoucher;
    private double discount;
    private static final int MAX_ITEMS = 100;
    private static final double TAX_RATE = 0.06;
    private static final double LOYALTY_THRESHOLD = 200.0;
    private static final double LOYALTY_DISCOUNT = 0.05;

    //Default constructor
    public Cart() {
        items = new Product[MAX_ITEMS];
        quantities = new int[MAX_ITEMS];
        itemCount = 0;
        appliedVoucher = "";
        discount = 0.0;
    }

    //scanItem: reads barcode and adds item to cart
    public void scanItem(String barcode, Product[] catalogue) {
        for (int i = 0; i < catalogue.length; i++) {
            if (catalogue[i] != null && catalogue[i].getBarcode().equals(barcode)) {
                //Check if item already in cart
                for (int j = 0; j < itemCount; j++) {
                    if (items[j].getBarcode().equals(barcode)) {
                        quantities[j]++;
                        System.out.println("Item scanned: " + catalogue[i].getName() + " - RM" + catalogue[i].getPrice());
                        return;
                    }
                }
                //New item in cart
                items[itemCount] = new Product(catalogue[i]);
                quantities[itemCount] = 1;
                itemCount++;
                System.out.println("Item scanned: " + catalogue[i].getName() + " - RM" + catalogue[i].getPrice());
                return;
            }
        }
        System.out.println("Item Not Found");
    }

    //displayCart: shows all scanned items with quantities and prices
    public void displayCart() {
        DecimalFormat df = new DecimalFormat("#.00");
        System.out.println("\n========== CURRENT CART ==========");
        System.out.println("Item\t\t\tQty\tPrice\t\tTotal");

        for (int i = 0; i < itemCount; i++) {
            double lineTotal = items[i].getPrice() * quantities[i];
            System.out.println(items[i].getName() + "\t\t" + quantities[i]
                + "\tRM" + df.format(items[i].getPrice())
                + "\t\tRM" + df.format(lineTotal));
        }
        System.out.println("==================================\n");
    }

    //applyVoucher: validates and applies a promo code
    public void applyVoucher(String code, String[] voucherCodes, double[] discountValues) {
        for (int i = 0; i < voucherCodes.length; i++) {
            if (voucherCodes[i].equals(code)) {
                appliedVoucher = code;
                discount = discountValues[i];
                System.out.println("Voucher applied: " + code + " - " + (discount * 100) + "% off");
                return;
            }
        }
        System.out.println("Invalid voucher code. No discount applied.");
        discount = 0.0;
    }

    //calculateTotal: computes subtotal, tax, and final bill
    public void calculateTotal() {
        DecimalFormat df = new DecimalFormat("#.00");
        double subtotal = 0.0;

        for (int i = 0; i < itemCount; i++) {
            subtotal += items[i].getPrice() * quantities[i];
        }

        double voucherDiscount = subtotal * discount;
        double totalDiscount = voucherDiscount;

        //Loyalty discount if subtotal exceeds RM200
        if (subtotal > LOYALTY_THRESHOLD) {
            double loyaltyDiscount = subtotal * LOYALTY_DISCOUNT;
            totalDiscount += loyaltyDiscount;
            System.out.println("Loyalty discount (" + (LOYALTY_DISCOUNT * 100) + "%) applied for purchases over RM" + (int)LOYALTY_THRESHOLD);
        }

        double afterDiscount = subtotal - totalDiscount;
        double tax = afterDiscount * TAX_RATE;
        double total = afterDiscount + tax;

        System.out.println("\n--- BILL SUMMARY ---");
        System.out.println("Subtotal:            RM" + df.format(subtotal));

        if (totalDiscount > 0) {
            System.out.println("Discount:           -RM" + df.format(totalDiscount));
        }

        System.out.println("After Discount:      RM" + df.format(afterDiscount));
        System.out.println("Tax (6% SST):        RM" + df.format(tax));
        System.out.println("Total:               RM" + df.format(total));
    }

    //printReceipt: displays the itemized receipt at checkout
    public void printReceipt() {
        DecimalFormat df = new DecimalFormat("#.00");
        double subtotal = 0.0;

        System.out.println("\n============================================");
        System.out.println("        SUPERMARKET SELF-CHECKOUT          ");
        System.out.println("            OFFICIAL RECEIPT                ");
        System.out.println("============================================");
        System.out.println("Item\t\t\tQty\tPrice\t\tTotal");
        System.out.println("--------------------------------------------");

        for (int i = 0; i < itemCount; i++) {
            double lineTotal = items[i].getPrice() * quantities[i];
            subtotal += lineTotal;
            System.out.println(items[i].getName() + "\t\t" + quantities[i]
                + "\tRM" + df.format(items[i].getPrice())
                + "\t\tRM" + df.format(lineTotal));
        }

        System.out.println("--------------------------------------------");
        System.out.println("Subtotal:\t\t\t\tRM" + df.format(subtotal));

        double voucherDiscount = subtotal * discount;
        double totalDiscount = voucherDiscount;

        if (subtotal > LOYALTY_THRESHOLD) {
            totalDiscount += subtotal * LOYALTY_DISCOUNT;
        }

        if (totalDiscount > 0) {
            System.out.println("Discount:\t\t\t       -RM" + df.format(totalDiscount));
        }

        double afterDiscount = subtotal - totalDiscount;
        double tax = afterDiscount * TAX_RATE;
        double total = afterDiscount + tax;

        System.out.println("Tax (6% SST):\t\t\t\tRM" + df.format(tax));
        System.out.println("--------------------------------------------");
        System.out.println("TOTAL:\t\t\t\t\tRM" + df.format(total));
        System.out.println("============================================");
        System.out.println("      Thank you for shopping with us!       ");
        System.out.println("============================================\n");
    }
}
