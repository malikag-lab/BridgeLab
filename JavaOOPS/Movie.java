/*
 * Program to Model a Movie Ticket Booking System
Problem Statement: Create a MovieTicket class with attributes movieName, seatNumber, and price. Add methods to:
Book a ticket (assign seat and update price).
Display ticket details.
Explanation: The MovieTicket class organizes ticket information with attributes. The methods handle booking logic and display ticket details.

 */
import java.util.*;
class MovieTicket{
    String movieName,seatNumber;
    int price;

    void setFields(String movieName1,String seatNumber1){
         movieName=movieName1;
         seatNumber=seatNumber1;
         char ch=seatNumber.charAt(0);
         if(ch=='A'|| ch=='B'|| ch=='C' || ch=='D' || ch=='E' || ch=='F' || ch=='G' || ch=='H' || ch=='I'){
            price=230;
         }
         else {
           price=490;
         }
    }

    void display(){
        System.out.print("The Movie Name is "+ movieName+ " , SeatNumber is "+ seatNumber+" and the price of the Seat is: "+price);
    }
}
public class Movie {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the Movie Name Please: ");
        String movieName1=sc.next();
        System.out.print("Enter the Seat Number Please: ");
        String seatNumber1=sc.next();

        MovieTicket obj=new MovieTicket();
        obj.setFields(movieName1, seatNumber1);
        obj.display();
    }
}
