/*Description: Develop a simplified e-commerce platform:
Create an abstract class Product with fields like productId, name, and price, and an abstract method calculateDiscount().
Extend it into concrete classes: Electronics, Clothing, and Groceries.
Implement an interface Taxable with methods calculateTax() and getTaxDetails() for applicable product categories.
Use encapsulation to protect product details, allowing updates only through setter methods.
Showcase polymorphism by creating a method that calculates and prints the final price (price + tax - discount) for a list of Product.
 */

abstract class Product {
    private int productId;
    private String name;
    private double price;

    Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    int getProductId() {
        return productId;
    }

    String getName() {
        return name;
    }

    double getPrice() {
        return price;
    }

    void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            System.out.println("Price must be positive!");
        }
    }

    abstract double calculateDiscount();

    public void displayDetails() {
        System.out.println("Product Id: " + productId);
        System.out.println("Product Name: " + name);
        System.out.println("Base Price: $" + price);
    }
}

interface Taxable {
    public double calculateTax();
    public String getTaxDetails();
}

class Electronics extends Product implements Taxable {
    Electronics(int productId, String name, double price) {
        super(productId, name, price);
    }

    double calculateDiscount() {
        return getPrice() * 0.10;
    }

    public double calculateTax() {
        return getPrice() * 0.18;
    }

    public String getTaxDetails() {
        return "18% GST on Electronics.";
    }
}

class Clothing extends Product implements Taxable {
    Clothing(int productId, String name, double price) {
        super(productId, name, price);
    }

    double calculateDiscount() {
        return getPrice() * 0.20;
    }

    public double calculateTax() {
        return getPrice() * 0.05;
    }

    public String getTaxDetails() {
        return "5% VAT on Clothing.";
    }
}

class Groceries extends Product {
    Groceries(int productId, String name, double price) {
        super(productId, name, price);
    }

    double calculateDiscount() {
        return getPrice() * 0.05;
    }
}

public class ECommerce {
    public static void main(String[] args) {
        Product p1 = new Electronics(101, "Laptop", 1000);
        p1.displayDetails();
        double discount1 = p1.calculateDiscount();
        double tax1 = ((Taxable)p1).calculateTax();
        System.out.println("Discount: $" + discount1);
        System.out.println("Tax: $" + tax1 + " (" + ((Taxable)p1).getTaxDetails() + ")");
        double finalPrice1 = p1.getPrice() - discount1 + tax1;
        System.out.println("Final Price: $" + finalPrice1);
        System.out.println("---------------------------------");

        Product p2 = new Clothing(102, "T-Shirt", 50);
        p2.displayDetails();
        double discount2 = p2.calculateDiscount();
        double tax2 = ((Taxable)p2).calculateTax();
        System.out.println("Discount: $" + discount2);
        System.out.println("Tax: $" + tax2 + " (" + ((Taxable)p2).getTaxDetails() + ")");
        double finalPrice2 = p2.getPrice() - discount2 + tax2;
        System.out.println("Final Price: $" + finalPrice2);
        System.out.println("---------------------------------");

        Product p3 = new Groceries(103, "Rice Bag", 40);
        p3.displayDetails();
        double discount3 = p3.calculateDiscount();
        System.out.println("Discount: $" + discount3);
        System.out.println("Tax: $0.0 (No tax on Groceries)");
        double finalPrice3 = p3.getPrice() - discount3;
        System.out.println("Final Price: $" + finalPrice3);
        System.out.println("---------------------------------");
    }
}
