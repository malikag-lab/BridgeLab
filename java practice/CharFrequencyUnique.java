import java.util.Scanner;

public class CharFrequencyUnique {
    static char[] uniqueCharacters(String text) {
        int n = text.length();
        char[] unique = new char[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            char c = text.charAt(i);
            boolean found = false;

            for (int j = 0; j < count; j++) {
                if (unique[j] == c) {
                    found = true;
                    break;
                }
            }
                if (!found) {
                unique[count] = c;
                count++;
            }
        }

        char[] result = new char[count];
        for (int i = 0; i < count; i++) {
            result[i] = unique[i];
        }
        return result;
    }

    static String[][] findFrequency(String text) {
        int[] freq = new int[256]; 

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            freq[c]++;
        }

        char[] unique = uniqueCharacters(text);

        String[][] result = new String[unique.length][2];
        for (int i = 0; i < unique.length; i++) {
            result[i][0] = String.valueOf(unique[i]);
            result[i][1] = String.valueOf(freq[unique[i]]);
        }

        return result;
    }

    static void display(String[][] result) {
        System.out.println("\nCharacter Frequency:");
        System.out.println("Char\tCount");
        System.out.println("-----------------");
        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i][0] + "\t" + result[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        String[][] result = findFrequency(input);

        display(result);

        sc.close();
    }
}
