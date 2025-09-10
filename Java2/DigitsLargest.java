import java.util.Scanner;

public class DigitsLargest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        
        while (number != 0) {
            int digit = number % 10; 
            number = number / 10;    

            if (index == maxDigit) {
                System.out.println("Reached max digit storage limit (" + maxDigit + "). Remaining digits ignored.");
                break;
            }

            digits[index] = digit;
            index++;
        }

       
        int largest = -1;
        int secondLargest = -1;

        
        for (int i = 0; i < index; i++) {
            int d = digits[i];
            if (d > largest) {
                secondLargest = largest;
                largest = d;
            } else if (d > secondLargest && d < largest) {
                secondLargest = d;
            }
        }

        
        System.out.println("\n--- Results ---");
        if (largest != -1) {
            System.out.println("Largest digit: " + largest);
        }
        if (secondLargest != -1) {
            System.out.println("Second largest digit: " + secondLargest);
        } else {
            System.out.println("Second largest digit not found (all digits are the same).");
        }

        scanner.close();
    }
}
