import java.util.Random;
import java.util.Scanner;

public class VotingEligibility {

    static int[] generateAges(int n) {
        Random rand = new Random();
        int[] ages = new int[n];
        for (int i = 0; i < n; i++) {
            ages[i] = rand.nextInt(90) + 10; 
        }
        return ages;
    }

    static String[][] checkEligibility(int[] ages) {
        String[][] result = new String[ages.length][2];

        for (int i = 0; i < ages.length; i++) {
            int age = ages[i];
            result[i][0] = String.valueOf(age);

            if (age < 0) {
                result[i][1] = "false"; 
            } else if (age >= 18) {
                result[i][1] = "true";
            } else {
                result[i][1] = "false"; 
            }
        }
        return result;
    }

    static void displayTable(String[][] table) {
        System.out.println("\nStudent\tAge\tCan Vote?");
        System.out.println("-----------------------------");
        for (int i = 0; i < table.length; i++) {
            System.out.println((i + 1) + "\t" + table[i][0] + "\t" + table[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        
        int[] ages = generateAges(n);

        
        String[][] table = checkEligibility(ages);

        
        displayTable(table);

        sc.close();
    }
}
