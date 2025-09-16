/*
 * Program to Simulate Student Report
Problem Statement: Create a Student class with attributes name, rollNumber, and marks. Add two methods:
To calculate the grade based on the marks.
To display the student's details and grade.
Explanation: The Student class organizes all relevant details about a student as attributes. Methods are used to calculate the grade and provide a way to display all information.

 */

import java.util.*;
class Student{
    String name,rollNumber;
    int marks;
    char Grade;

    void calculateGrade(int marks1){
        marks=marks1;
       if(marks>=80){
           Grade='A';
       }
       else if(marks>=70 && marks<=79){
           Grade='B';
       }
       else if(marks>=60 && marks<=69){
           Grade='C';
       }
       else if(marks>=50 && marks<=59){
           Grade='D';
       }
       else if(marks>=40 && marks<=49){
          Grade='E';
       }
       else{
          Grade='F';
       }
    }

    void display(String name1,String rollNumber1){
         name=name1;
         rollNumber=rollNumber1;
         System.out.println("The Name of the student is: "+name);
         System.out.println("The Roll Number of the Student is: "+rollNumber);
         System.out.println("The Marks of the Student are: "+marks+" and the Grade is: "+Grade);
    }
}
public class StudentReport {
 public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("Please Enter the Name of the Student: ");
    String name1=sc.next();
    System.out.print("Please Enter the Roll Number of the Student: ");
    String rollNumber1=sc.next();
    System.out.print("Please Enter the Marks of the Student: ");
    int marks1=sc.nextInt();
    System.out.println();

    Student obj=new Student();
    obj.calculateGrade(marks1);
    obj.display(name1, rollNumber1);

 }   
}
