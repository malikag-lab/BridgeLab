/*Write a program to return all the characters in a string using the user-defined method,  compare the result with the String built-in toCharArray() method, and display the result
Hint => 
Take user input using the  Scanner next() method to take the text into a String variable
Write a method to return the characters in a string without using the toCharArray() 
Write a method to compare two string arrays and return a boolean result
In the main() call the user-defined method and the String built-in ​​toCharArray() method, compare the 2 arrays, and finally display the result
 */
import java.util.*;
import java.lang.*;
public class ReturnAllChars {
    char [] ReturnCharacters(String input,int size){
         char [] ch=new char[size];
         for(int i=0;i<size;i++){
            ch[i]=input.charAt(i);
         }

         return ch;
        
    }
    boolean CompareStrings(String []arr, String []arr2){
        boolean EqualOrNot=false;
            for(int i=0;i<arr.length;i++){
                if(arr[i].equals(arr2[i])){
                     EqualOrNot=true;
                }
                else{
                    EqualOrNot=false;
                    break;
                }
            }
        

        return EqualOrNot;
    }


    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Please Enter the String you wish: ");
        String input=sc.next();
        int size=input.length();
         ReturnAllChars obj= new ReturnAllChars();
        char [] chArray=new char[size];
        char [] chArray2=new char[size];
        chArray=obj.ReturnCharacters(input, size);
        System.out.println("The Display of the character Array from the String entered:  ");
        for(int i=0;i<size;i++){
            System.out.println("Characters at element : "+i+" are: "+chArray[i]);

        }

        chArray2=input.toCharArray();
        boolean CharEqual=false;
        for(int i=0;i<size;i++){
            if(chArray[i]==chArray2[i]){
               CharEqual=true;
            }
            else{
                CharEqual=false;
                break;
            }
        }
        System.out.println();
        System.out.println("Are the two Chracter Arrays same? : "+CharEqual);

        
        
        System.out.print("Please Enter the size of the First String Array: ");
        int sizeArr=sc.nextInt();
        System.out.print("Please Enter the size of the Second String Array: ");
        System.out.println();
        int sizeArr2=sc.nextInt();
        String [] arr=new String[sizeArr];
        String [] arr2=new String[sizeArr2];
        for(int i=0;i<sizeArr;i++){
           System.out.print("Please Enter the element "+i+" for the  First string: ");
           arr[i]=sc.next();
        }
        System.out.println();
        for(int i=0;i<sizeArr2;i++){
           System.out.print("Please Enter the element "+i+" for the Second string: ");
           arr2[i]=sc.next();
        }
        if(sizeArr!=sizeArr2){
            System.out.println("The Two Strings do not have the same size");
        }
        else{
        boolean result=obj.CompareStrings(arr, arr2);
        System.out.println("Are the two Strings same? : "+result);
        }
    }
}
