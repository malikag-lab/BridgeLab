/*
 * Program to Compute Area of a Circle
Problem Statement: Write a program to create a Circle class with an attribute radius. Add methods to calculate and display the area and circumference of the circle.
 */
import java.util.*;
class Circle{
    double radius;
    double area,circumference;
    void ComputeArea(double radius){
        area=Math.PI*radius*radius;
        circumference=Math.PI*2*radius;
    }

    void Display(){
        System.out.printf("Area of the Circle is: %5.2f\n", area);
        System.out.printf("Circumference of the Circle is: %5.2f\n ",circumference);
    }
}


public class AreaExample {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Please Enter the Radius of the Circle: ");
        double radii=sc.nextDouble();
        
        Circle obj=new Circle();
        obj.ComputeArea(radii);
        obj.Display();
    }
}
