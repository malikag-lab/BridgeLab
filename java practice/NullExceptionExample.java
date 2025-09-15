/*Write a program to demonstrate NullPointerException. 
Hint => 
Write a Method to generate the Exception. Here define the variable text and initialize it to null. Then call one of the String Method to generate the exception
Write the Method to demonstrate NullPointerException. Here define the variable text and initialize it to null. Then write try catch block for handling the Exception while accessing one of the String method
From the main Firstly call the method to generate the Exception then refactor the code to call the method to handle the RuntimeException
 */
import java.util.*;
public class NullExceptionExample {
    void ExceptionMethod(){
        String text=null;
        String str=text.substring(0,3);
        System.out.println("The Substring of the string "+text+" is:"+str);

    }
    void NullPoint(){
        String text=null;
        try {
            String str=text.substring(0,3);
        } catch (NullPointerException e) {
            System.out.println(" Exception caught: "+e);
        }
        System.out.println(" This line is always executed ");
    }
public static void main(String[] args) {
    NullExceptionExample obj=new NullExceptionExample();
    obj.NullPoint();

}
}
