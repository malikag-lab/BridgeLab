public class NumberChecker3 {

    
    public static int countDigits(int num) {
        int count = 0;
        while (num > 0) {
            count++;
            num /= 10;
        }
        return count;
    }

    
    public static int[] getDigits(int num) {
        int n = countDigits(num);
        int[] arr = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            arr[i] = num % 10;
            num /= 10;
        }
        return arr;
    }

    
    public static int[] reverseArray(int[] arr) {
        int n = arr.length;
        int[] rev = new int[n];
        for (int i = 0; i < n; i++) rev[i] = arr[n - 1 - i];
        return rev;
    }

    
    public static boolean areEqual(int[] arr1, int[] arr2) {
        if (arr1.length != arr2.length) return false;
        for (int i = 0; i < arr1.length; i++)
            if (arr1[i] != arr2[i]) return false;
        return true;
    }

   
    public static boolean isPalindrome(int[] digits) {
        int[] rev = reverseArray(digits);
        return areEqual(digits, rev);
    }

    
    public static boolean isDuck(int[] digits) {
        for (int d : digits) if (d == 0) return true;
        return false;
    }

    
    public static void main(String[] args) {
        int num = 121; 
        int[] digits = getDigits(num);

        System.out.println("Number: " + num);
        System.out.println("Count of digits: " + countDigits(num));

        System.out.print("Digits: ");
        for (int d : digits) System.out.print(d + " ");
        System.out.println();

        System.out.print("Reversed: ");
        int[] rev = reverseArray(digits);
        for (int d : rev) System.out.print(d + " ");
        System.out.println();

        System.out.println("Palindrome? " + isPalindrome(digits));
        System.out.println("Duck Number? " + isDuck(digits));
    }
}
