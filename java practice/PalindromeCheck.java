import java.util.Scanner;

public class PalindromeCheck {
    static boolean isPalindromeIterative(String text) {
        int start = 0;
        int end = text.length() - 1;

        while (start < end) {
            if (text.charAt(start) != text.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    static boolean isPalindromeRecursive(String text, int start, int end) {
        if (start >= end) return true;  

        if (text.charAt(start) != text.charAt(end)) return false;

        return isPalindromeRecursive(text, start + 1, end - 1);
    }

    static boolean isPalindromeArray(String text) {
        char[] original = text.toCharArray();
        char[] reverse = new char[original.length];

        for (int i = 0; i < original.length; i++) {
            reverse[i] = original[original.length - 1 - i];
        }

        for (int i = 0; i < original.length; i++) {
            if (original[i] != reverse[i]) return false;
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a text: ");
        String input = sc.nextLine();

        boolean resultIterative = isPalindromeIterative(input);

        boolean resultRecursive = isPalindromeRecursive(input, 0, input.length() - 1);

        boolean resultArray = isPalindromeArray(input);

        System.out.println("\nPalindrome Check Results:");
        System.out.println("Iterative Method: " + (resultIterative ? "Palindrome" : "Not Palindrome"));
        System.out.println("Recursive Method: " + (resultRecursive ? "Palindrome" : "Not Palindrome"));
        System.out.println("Array Method    : " + (resultArray ? "Palindrome" : "Not Palindrome"));

        sc.close();
    }
}
