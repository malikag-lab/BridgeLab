/*Write a program to demonstrate StringIndexOutOfBoundsException
Hint => 
Define a variable of type String and take user input to assign a value
Write a Method to generate the Exception. Access the index using charAt() beyond the length of the String. This will generate a runtime exception and abruptly stop the program.
Write the Method to demonstrate StringIndexOutOfBoundsException. Access the index using charAt() beyond the length of the String. Then write try catch block for Exception while accessing the String method
From the main Firstly call the method to generate the Exception then call the method to handle the RuntimeException
 */
import java.util.*;
public class StringIndex {
    void CausingException(String input,int size){
         char str=input.charAt(size+1);
    }
    void CatchingExcpetion(String input, int size){
         try {
            char ch=input.charAt(size+1);

         } catch (StringIndexOutOfBoundsException e) {
            System.out.println(" Exception Caught: "+e);
         }
         System.out.println("This Statement will always Execute");
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Please Enter a String: ");
        String input=sc.next();
        int size=input.length();

        StringIndex obj=new StringIndex();
        obj.CatchingExcpetion(input, size);
        
    }
}
