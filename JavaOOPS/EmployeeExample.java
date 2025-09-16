/*
 * Program to Display Employee Details
Problem Statement: Write a program to create an Employee class with attributes name, id, and salary. Add a method to display the details.

 */
import java.util.*;
class Employee{
 String name,id;
 int salary;
 

 void displayDetails(String nameArg, String idArg, int salaryArg){
     name=nameArg;
     id=idArg;
     salary=salaryArg;

    System.out.println("The Name of the Employee is: "+name);
    System.out.println("The ID of the Employee is: "+id);
    System.out.println("The Salary of the Employee is: "+salary);

 }

}

public class EmployeeExample{
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("Please Enter the Name of the Employee: ");
    String nameArg=sc.nextLine();
    System.out.print("Please Enter the Id of the Employee: ");
    String idArg=sc.nextLine();
    System.out.print("Please Enter the Salary of the Employee: ");
    int salaryArg=sc.nextInt();

    Employee obj=new Employee();
    System.out.println();
    System.out.println("The Details of the Employee are as belows: ");
    obj.displayDetails(nameArg, idArg, salaryArg);
}
}