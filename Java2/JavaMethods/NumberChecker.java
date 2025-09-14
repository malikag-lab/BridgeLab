public class NumberChecker {

    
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

   
    public static boolean isDuck(int[] digits) {
        for (int d : digits) if (d == 0) return true;
        return false;
    }

    
    public static boolean isArmstrong(int[] digits, int num) {
        int n = digits.length, sum = 0;
        for (int d : digits) sum += Math.pow(d, n);
        return sum == num;
    }

    
    public static void largestTwo(int[] digits) {
        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE;
        for (int d : digits) {
            if (d > max1) { max2 = max1; max1 = d; }
            else if (d > max2 && d != max1) max2 = d;
        }
        System.out.println("Largest: " + max1 + ", Second Largest: " + max2);
    }

    
    public static void smallestTwo(int[] digits) {
        int min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;
        for (int d : digits) {
            if (d < min1) { min2 = min1; min1 = d; }
            else if (d < min2 && d != min1) min2 = d;
        }
        System.out.println("Smallest: " + min1 + ", Second Smallest: " + min2);
    }

    
    public static void main(String[] args) {
        int num = 153; 
        int[] digits = getDigits(num);

        System.out.println("Number: " + num);
        System.out.println("Count of digits: " + countDigits(num));

        System.out.print("Digits: ");
        for (int d : digits) System.out.print(d + " ");
        System.out.println();

        System.out.println("Duck Number? " + isDuck(digits));
        System.out.println("Armstrong Number? " + isArmstrong(digits, num));
        largestTwo(digits);
        smallestTwo(digits);
    }
}
