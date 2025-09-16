/*
 * Program to Handle Book Details
Problem Statement: Write a program to create a Book class with attributes title, author, and price. Add a method to display the book details.
 */
import java.util.*;
class Book{

    String title,author;
    int price;

    void display(int PriceBook, String BookName, String AuthorBook){
        title=BookName;
        author=AuthorBook;
        price=PriceBook;

        System.out.println("The Name of the Book is: "+title);
        System.out.println("The Author of the Book is: "+author);
        System.out.println("The Price of the Book is: "+price);
    }
}

public class BookExample {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Please Enter the Price of the Book: ");
        int PriceBook=sc.nextInt();
        System.out.print("Please Enter the Name of the Book: ");
        String BookName=sc.next();
        System.out.print("Please Enter the Author of the Book: ");
        String AuthorBook=sc.next();
        System.out.println();

        Book obj=new Book();
        obj.display(PriceBook,BookName,AuthorBook);
    }
}
