/*Write a program to create a substring from a String using the charAt() method. Also, use the String built-in method substring() to find the substring of the text. Finally Compare the the two strings and display the results
Hint => 
Take user input using the  Scanner next() method to take the String variable and also the start and the end index to get the substring from the given text
Write a method to create a substring from a string using the charAt() method with the string, start, and end index as the parameters
Write a method to compare two strings using the charAt() method and return a boolean result
Use the String built-in method substring() to get the substring and compare the two strings. And finally display the result
 */
import java.util.*;
public class CreateSubstring {
    String generateSubString(String input, int start, int end){
        String output="";
        for(int i=start;i<end;i++){
            output+=input.charAt(i);
        }
        
        return output;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Please Enter the String that you wish to create a Substring for: ");
        String input=sc.next();
        System.out.print("Please Enter the starting index for Substring: ");
        int start=sc.nextInt();
        System.out.print("Please Enter the Ending index for Substring: ");
        int end=sc.nextInt();


        CreateSubstring obj=new CreateSubstring();
        System.out.println("The result of the Substring using charAt is: "+obj.generateSubString(input, start, end)+" and by using the built in method, it is: "+input.substring(start,end));

        

    }
}
