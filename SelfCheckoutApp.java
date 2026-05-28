import java.util.*;

public class SelfCheckoutApp {
    public static void main(String[] args) {
        Scanner scanNum = new Scanner(System.in);
        Scanner scanText = new Scanner(System.in);

        //Product catalogue
        Product[] catalogue = {
            new Product("001", "Fresh Milk", 6.50),
            new Product("002", "Wholemeal Bread", 3.50),
            new Product("003", "Eggs (10 pcs)", 12.00),
            new Product("004", "Rice (5kg)", 15.00),
            new Product("005", "Cooking Oil", 8.50),
            new Product("006", "Sugar (1kg)", 4.00),
            new Product("007", "Ground Coffee", 25.00),
            new Product("008", "Cream Crackers", 5.50),
            new Product("009", "Mineral Water", 3.00),
            new Product("010", "Chocolate Bar", 7.50)
        };

        //Voucher codes and discount values
        String[] voucherCodes = {"SAVE10", "SAVE5", "WELCOME"};
        double[] discountValues = {0.10, 0.05, 0.15};

        //Welcome customer
        System.out.println("============================================");
        System.out.println("  WELCOME TO SUPERMARKET SELF-CHECKOUT     ");
        System.out.println("============================================");

        Cart cart = new Cart();

        //Loop to keep scanning items until checkout
        String input;
        while (true) {
            System.out.print("\nEnter barcode to scan item (or type 'done' to checkout): ");
            input = scanText.nextLine();

            if (input.equalsIgnoreCase("done")) {
                break;
            }

            cart.scanItem(input, catalogue);
        }

        //Display cart
        cart.displayCart();

        //Apply voucher
        System.out.print("Enter voucher code (or press Enter to skip): ");
        String voucherInput = scanText.nextLine();

        if (!voucherInput.isEmpty()) {
            cart.applyVoucher(voucherInput, voucherCodes, discountValues);
        }

        //Calculate total
        cart.calculateTotal();

        //Print receipt
        cart.printReceipt();

        System.out.println("Have a nice day!");
    }
}
