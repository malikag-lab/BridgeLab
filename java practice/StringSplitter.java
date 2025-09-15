import java.util.Scanner;

public class StringSplitter {

    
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

        
        int[] spaceIndexes = new int[wordCount + 1];
        int idx = 0;
        for (int i = 0; i < len; i++) {
            if (text.charAt(i) == ' ') {
                spaceIndexes[++idx] = i;
            }
        }
        spaceIndexes[wordCount] = len; 

        
        String[] words = new String[wordCount];
        int start = 0;
        for (int i = 0; i < wordCount; i++) {
            int end = spaceIndexes[i];
            if (i > 0) start = spaceIndexes[i - 1] + 1;
            words[i] = text.substring(start, end);
        }

        return words;
    }

    
    static boolean compareArrays(String[] arr1, String[] arr2) {
        if (arr1.length != arr2.length) return false;
        for (int i = 0; i < arr1.length; i++) {
            if (!arr1[i].equals(arr2[i])) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String input = sc.nextLine();

        String[] customWords = customSplit(input);

        String[] builtInWords = input.split(" ");

        boolean isSame = compareArrays(customWords, builtInWords);

        System.out.println("Custom Split:");
        for (String word : customWords) {
            System.out.println(word);
        }

        System.out.println("\nBuilt-in Split:");
        for (String word : builtInWords) {
            System.out.println(word);
        }

        System.out.println("\nAre both results same? " + isSame);

        sc.close();
    }
}
