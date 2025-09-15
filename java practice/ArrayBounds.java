/*Write a program to demonstrate ArrayIndexOutOfBoundsException
Hint => 
Define a variable of array of names and take input from the user
Write a Method to generate the Exception. Here access index larger then the length of the array. This will generate a runtime exception and abruptly stop the program. 
Write the Method to demonstrate ArrayIndexOutOfBoundsException. Here access index larger then the length of the array. This will generate a runtime exception. Use the try-catch block to handle the ArrayIndexOutOfBoundsException and the generic runtime exception
From the main Firstly call the method to generate the Exception then call the method to handle the RuntimeException
 */
import java.util.*;
public class ArrayBounds {
    void CheckArray(int []arr,int size){
         int num=arr[size+1];
         System.out.println(num);
    }
    void CheckError(int []arr,int size){
        try {
            int num=arr[size+1];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception Caught : "+e);
        }
        System.out.println("The Exception ArrayOutOfBoundsException has been handled successfully");
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Please Enter the Size of the Array: ");
        int size=sc.nextInt();
        int [] arr=new int[size];
        
        for(int i=0;i<size;i++){
            System.out.print("Please Enter the Element at index  "+i+" : ");
            arr[i]=sc.nextInt();
        }
    
        ArrayBounds obj= new ArrayBounds();
        obj.CheckError(arr, size);

    }
}
