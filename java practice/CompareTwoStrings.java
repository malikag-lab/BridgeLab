/*Write a program to compare two strings using the charAt() method and check the result with the built-in String equals() method
Hint => 
Take user input using the  Scanner next() method for 2 String variables
Write a method to compare two strings using the charAt() method and return a boolean result
Use the String Built-In method to check if the results are the same and display the result 
 */

 import java.util.*;
 public class CompareTwoStrings{
    boolean compareStrings(String input,String input2){
        
        if(input.length()!=input2.length()){
            return false;
        }

        for(int i=0;i<input.length();i++){
            if(input.charAt(i)!=input2.charAt(i)){
                return false;
            }
        }

        return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Please Enter the First String: ");
        String input=sc.nextLine();

        System.out.print("Please Enter the Second String: ");
        String input2=sc.nextLine();

        CompareTwoStrings obj=new CompareTwoStrings();
        
        System.out.println("The results using CharAt are:  "+obj.compareStrings(input, input2)+" and the results using built in Equals method is: "+(input.equals(input2)));

    }
 }