/*Write a program to demonstrate IllegalArgumentException
Hint => 
Define a variable of type String and take user input to assign a value
Write a Method to generate the Exception. Here use the subString() and set the start index to be greater than the end index. This will generate a runtime exception and abruptly stop the program. 
Write the Method to demonstrate IllegalArgumentException. Here use the subString() and set the start index to be greater than the end index. This will generate a runtime exception. Use the try-catch block to handle the IllegalArgumentException and the generic runtime exception
From the main Firstly call the method to generate the Exception then call the method to handle the RuntimeException
 */
import java.util.*;
public class IllegalArg {
    void MaxIndex(String input, int size){
        String str=input.substring(size,3);
    }
    void StringBound(String input, int size){
        try {
            String str=input.substring(size,3);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println(" Exception Caught: "+e);
        }
        System.out.println("This was to handle the StringOutOfBoundsException");
    }
    void IllegalArgs(String input, int size){
        try {
            String str=input.substring(size,3);

        } catch (IllegalArgumentException e) {
           System.out.println(" Exception Caught: "+e);
        }
        System.out.println("This was to handle the IllegalArgumentsException");
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Please Enter the Value of the String: ");
        String input=sc.next();
        int size=input.length();

        IllegalArg obj=new IllegalArg();
        obj.StringBound(input, size);
        obj.IllegalArgs(input, size);

    }
}
