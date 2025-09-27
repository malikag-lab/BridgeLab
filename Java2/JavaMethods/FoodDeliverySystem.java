abstract class FoodItem {
    private String itemName;
    private double price;
    private int quantity;

    FoodItem(String itemName, double price, int quantity) {
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    String getItemName() {
        return itemName;
    }

    double getPrice() {
        return price;
    }

    int getQuantity() {
        return quantity;
    }

    public void getItemDetails() {
        System.out.println("Item Name: " + itemName);
        System.out.println("Price per unit: $" + price);
        System.out.println("Quantity: " + quantity);
    }

    abstract double calculateTotalPrice();
}

interface Discountable {
    public double applyDiscount(double discountPercentage);
    public String getDiscountDetails();
}

class VegItem extends FoodItem implements Discountable {
    private double discountApplied;

    VegItem(String itemName, double price, int quantity) {
        super(itemName, price, quantity);
    }

    double calculateTotalPrice() {
        return getPrice() * getQuantity();
    }

    public double applyDiscount(double discountPercentage) {
        double total = calculateTotalPrice();
        discountApplied = (total * discountPercentage) / 100;
        return total - discountApplied;
    }

    public String getDiscountDetails() {
        return "Discount Applied on Veg Item: $" + discountApplied;
    }
}

class NonVegItem extends FoodItem implements Discountable {
    private double discountApplied;
    private double extraCharge = 20; // extra handling charge per item

    NonVegItem(String itemName, double price, int quantity) {
        super(itemName, price, quantity);
    }

    double calculateTotalPrice() {
        return (getPrice() * getQuantity()) + (extraCharge * getQuantity());
    }

    public double applyDiscount(double discountPercentage) {
        double total = calculateTotalPrice();
        discountApplied = (total * discountPercentage) / 100;
        return total - discountApplied;
    }

    public String getDiscountDetails() {
        return "Discount Applied on Non-Veg Item: $" + discountApplied;
    }
}

public class FoodDeliverySystem {
    public static void main(String[] args) {
        FoodItem item1 = new VegItem("Paneer Butter Masala", 150, 2);
        item1.getItemDetails();
        double total1 = item1.calculateTotalPrice();
        System.out.println("Total Price (before discount): $" + total1);
        double finalPrice1 = ((Discountable)item1).applyDiscount(10);
        System.out.println("Final Price (after discount): $" + finalPrice1);
        System.out.println(((Discountable)item1).getDiscountDetails());
        System.out.println("---------------------------------");

        FoodItem item2 = new NonVegItem("Chicken Biryani", 200, 3);
        item2.getItemDetails();
        double total2 = item2.calculateTotalPrice();
        System.out.println("Total Price (before discount): $" + total2);
        double finalPrice2 = ((Discountable)item2).applyDiscount(15);
        System.out.println("Final Price (after discount): $" + finalPrice2);
        System.out.println(((Discountable)item2).getDiscountDetails());
        System.out.println("---------------------------------");
    }
}
