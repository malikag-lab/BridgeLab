/*
 * Program to Simulate a Shopping Cart
Problem Statement: Create a CartItem class with attributes itemName, price, and quantity. Add methods to:
Add an item to the cart.
Remove an item from the cart.
Display the total cost.
Explanation: The CartItem class models a shopping cart item. The methods handle cart operations like adding or removing items and calculating the total cost.
 */
import java.util.*;
class CartItem{
  String itemName;
  int price,quantity,totalCost;

  void setFields(String itemName1,int quantity1){
   itemName=itemName1;
   quantity=quantity1;

   if(itemName.equals("TeeShirt")){
    price=3500;
   }
   else if(itemName.equals("Pants")){
    price=1999;
   }
   else if(itemName.equals("Dress")){
    price=2599;
   }
   else{
    price=1720;
   }
  }

  void AddToCart(){
    System.out.println("Your cart has "+quantity+" of "+itemName);
  }

  void RemoveFromCart(int input3){
    quantity-=input3;
    System.out.println("Your cart now has "+quantity+" of "+itemName);
  }

  void display(){
    System.out.println("The total cost of your items is: "+(quantity*price));
  }
}
public class ShoppingCart {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Please Enter the Name of the Item you wish to purchase from options\nTeeShirt \nPants\nDress\nJeans\nEnter your item:  ");
        String itemName1=sc.next();
        System.out.print("Please Enter the Quantity of "+itemName1+" you wish to purchase: ");
        int quantity1=sc.nextInt();

        CartItem obj=new CartItem();
        obj.setFields(itemName1, quantity1);
        System.out.print("Do you wish to add the items to cart? Enter yes if you wish so: ");
        String input=sc.next();
        if(input.equals("yes")){
            obj.AddToCart();
        }
        System.out.print("Do you wish to remove the items from cart? Enter yes if you wish so: ");
        String input1=sc.next();
        if(input.equals("yes")){
            System.out.print("How many items do you wish to remove? ");
            int input3=sc.nextInt();
            obj.RemoveFromCart(input3);
        }

        obj.display();
    }
}
