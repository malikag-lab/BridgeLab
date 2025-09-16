/*
 * Program to Track Inventory of Items
Problem Statement: Create an Item class with attributes itemCode, itemName, and price. Add a method to display item details and calculate the total cost for a given quantity.
 */
import java.util.*;
class Item{
   String itemCode,itemName;
   int price,quantity;

   void display(String itemCode1, String itemName1, int price1,int quantity1){
        itemCode=itemCode1;
        itemName=itemName1;
        price=price1;
        quantity=quantity1;
        System.out.println("The Code of the item is: "+itemCode);
        System.out.println("The Name of the item is: "+itemName);
        System.out.println("The Quantity of the item is: "+quantity);
        System.out.println("The Total Cost of the item is: "+quantity*price);

   }
}
public class Inventory {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the Code of the item: ");
        String itemCode1=sc.next();
        System.out.print("Enter the Name of the item: ");
        String itemName1=sc.next();
        System.out.print("Enter the Price of the item: ");
        int price1=sc.nextInt();
        System.out.print("Enter the Quantity of the item: ");
        int quantity1=sc.nextInt();
        System.out.println();

        Item obj=new Item();
        obj.display(itemCode1, itemName1, price1, quantity1);

    }
}
