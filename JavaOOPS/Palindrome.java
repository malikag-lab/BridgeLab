/*
 * Program to Check Palindrome String
Problem Statement: 	Create a PalindromeChecker class with an attribute text. Add methods to:
Check if the text is a palindrome.
Display the result.
Explanation: The PalindromeChecker class holds the text attribute. The methods operate on this attribute to verify its palindrome status and display the result.

 */
import java.util.*;
class PalindromeChecker{
    String text;

    void setFields(String input){
        text=input;
    }
    boolean isStringPalindrome(int start, int end){
        if(start>=end){
            return true;
            
        }
         if(text.charAt(start)!=text.charAt(end)){
            return false;
        }
        else{
            return isStringPalindrome(start+1, end-1);
        }
    }
}
public class Palindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Please input the string you wish to check: ");
        String input=sc.next();

        PalindromeChecker obj=new PalindromeChecker();
        obj.setFields(input);
        System.out.print("Is the String a Palindrome? ");
        System.out.println(obj.isStringPalindrome(0, input.length()-1));
    }
}
