public class Product {
    private String barcode;
    private String name;
    private double price;

    //Default constructor
    public Product() {
        barcode = "";
        name = "";
        price = 0.0;
    }

    //Normal constructor
    public Product(String bc, String nm, double pr) {
        barcode = bc;
        name = nm;
        price = pr;
    }

    //Copy constructor
    public Product(Product copy) {
        barcode = copy.barcode;
        name = copy.name;
        price = copy.price;
    }

    //Getter
    public String getBarcode() {
        return barcode;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    //Setter
    public void setBarcode(String bc) {
        barcode = bc;
    }

    public void setName(String nm) {
        name = nm;
    }

    public void setPrice(double pr) {
        price = pr;
    }

    //Printer
    public String toString() {
        return "Barcode: " + barcode + ", Name: " + name + ", Price: RM" + price;
    }
}
