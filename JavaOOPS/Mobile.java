/*
 * Program to Handle Mobile Phone Details
Problem Statement: Create a MobilePhone class with attributes brand, model, and price. Add a method to display all the details of the phone. The MobilePhone class uses attributes to store the phone's characteristics. The method is used to retrieve and display this information for each object.
 */

import java.util.Scanner;

class MobilePhone{
     String brand,model;
     int price;

     void display(String brand1,String model1, int price1){
        brand=brand1;
        model=model1;
        price=price1;
        System.out.println("The Brand of the Phone is: "+brand);
        System.out.println("The Model of the Phone is: "+model);
        System.out.println("The Price of the Phone is: "+price);

     }
}
public class Mobile {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Please Enter the Brand of the Phone: ");
        String brand1=sc.next();
        System.out.print("Please Enter the Model of the Phone: ");
        String model1=sc.next();
        System.out.print("Please Enter the price of the Phone: ");
        int price1=sc.nextInt();
        System.out.println();
        MobilePhone obj=new MobilePhone();
        obj.display(brand1, model1, price1);
    }
}
