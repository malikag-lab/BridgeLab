import java.util.Scanner;

public class StoreNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        double[] numbers = new double[10];
        double total = 0.0;  
        int index = 0;       

        System.out.println("Enter numbers (up to 10). Enter 0 or a negative number to stop:");

        
        while (true) {
            System.out.print("Enter number " + (index + 1) + ": ");
            double input = scanner.nextDouble();

            
            if (input <= 0) {
                break;
            }

            
            if (index == 10) {
                System.out.println("Array is full. Stopping input.");
                break;
            }

            
            numbers[index] = input;
            index++;
        }

        
        System.out.println("\nNumbers entered:");
        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
            total += numbers[i];
        }

        
        System.out.println("Sum of all numbers: " + total);

        scanner.close();
    }
}
