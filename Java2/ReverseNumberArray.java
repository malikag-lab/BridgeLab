import java.util.Scanner;

public class ReverseNumberArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        
        int tempNumber = Math.abs(number);

        
        int count = 0;
        int temp = tempNumber;
        while (temp > 0) {
            temp /= 10;
            count++;
        }

        
        int[] digits = new int[count];
        temp = tempNumber;
        for (int i = count - 1; i >= 0; i--) {
            digits[i] = temp % 10;
            temp /= 10;
        }

        
        int[] reverseDigits = new int[count];
        for (int i = 0; i < count; i++) {
            reverseDigits[i] = digits[count - 1 - i];
        }

        
        System.out.println("\nOriginal digits array:");
        for (int d : digits) {
            System.out.print(d + " ");
        }

        System.out.println("\nReversed digits array:");
        for (int d : reverseDigits) {
            System.out.print(d + " ");
        }

        System.out.println("\n\nReversed number:");
        if (number < 0) {
            System.out.print("-");
        }
        for (int d : reverseDigits) {
            System.out.print(d);
        }

        scanner.close();
    }
}
