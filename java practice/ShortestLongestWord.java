import java.util.Scanner;

public class ShortestLongestWord {

    static int findLength(String str) {
        int count = 0;
        for (char c : str.toCharArray()) {
            count++;
        }
        return count;
    }

    static String[] customSplit(String text) {
        int len = findLength(text);

        int wordCount = 1;
        for (int i = 0; i < len; i++) {
            if (text.charAt(i) == ' ') {
                wordCount++;
            }
        }

        String[] words = new String[wordCount];
        int start = 0, index = 0;
        for (int i = 0; i < len; i++) {
            if (text.charAt(i) == ' ') {
                words[index++] = text.substring(start, i);
                start = i + 1;
            }
        }
        words[index] = text.substring(start, len);

        return words;
    }

    static String[][] wordLengthTable(String[] words) {
        String[][] table = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            table[i][0] = words[i];
            table[i][1] = String.valueOf(findLength(words[i])); 
        }
        return table;
    }

    static int[] findShortestLongest(String[][] table) {
        int minIndex = 0, maxIndex = 0;

        for (int i = 1; i < table.length; i++) {
            int length = Integer.parseInt(table[i][1]);
            int minLength = Integer.parseInt(table[minIndex][1]);
            int maxLength = Integer.parseInt(table[maxIndex][1]);

            if (length < minLength) {
                minIndex = i;
            }
            if (length > maxLength) {
                maxIndex = i;
            }
        }

        return new int[]{minIndex, maxIndex};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String input = sc.nextLine();

        String[] words = customSplit(input);

        String[][] table = wordLengthTable(words);

        int[] result = findShortestLongest(table);
        int minIndex = result[0];
        int maxIndex = result[1];

        System.out.println("\nWord\tLength");
        for (int i = 0; i < table.length; i++) {
            System.out.println(table[i][0] + "\t" + Integer.parseInt(table[i][1]));
        }

        System.out.println("\nShortest word: " + table[minIndex][0] + " (Length: " + table[minIndex][1] + ")");
        System.out.println("Longest word: " + table[maxIndex][0] + " (Length: " + table[maxIndex][1] + ")");

        sc.close();
    }
}
