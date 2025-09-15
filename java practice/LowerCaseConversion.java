import java.util.Scanner;

public class LowerCaseConversion {

    static String toLowerCustom(String text) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                c = (char) (c + 32); 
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

        String lowerCustom = toLowerCustom(input);

        String lowerBuiltIn = input.toLowerCase();

        boolean isEqual = compareStrings(lowerCustom, lowerBuiltIn);

        System.out.println("Custom Lowercase: " + lowerCustom);
        System.out.println("Built-in Lowercase: " + lowerBuiltIn);
        System.out.println("Do both results match? " + (isEqual ? "Yes" : "No"));

        sc.close();
    }
}
