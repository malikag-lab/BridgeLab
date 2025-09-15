import java.util.Scanner;

public class UpperCaseConversion {

    static String toUpperCustom(String text) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            
            if (c >= 'a' && c <= 'z') {
                c = (char) (c - 32); 
            }
            result += c;
        }
        return result;
    }

    static boolean compareStrings(String s1, String s2) {
        if (s1.length() != s2.length()) return false;

        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a text: ");
        String input = sc.nextLine();

        String upperCustom = toUpperCustom(input);

        String upperBuiltIn = input.toUpperCase();

        boolean isEqual = compareStrings(upperCustom, upperBuiltIn);

        System.out.println("Custom Uppercase: " + upperCustom);
        System.out.println("Built-in Uppercase: " + upperBuiltIn);
        System.out.println("Do both results match? " + (isEqual ? "Yes" : "No"));

        sc.close();
    }
}
