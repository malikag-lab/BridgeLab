
import java.util.Scanner;

public class FriendsAnalyser {

    public static int findYoungest(int[] ages) {
        int youngest = ages[0];
        for (int i = 1; i < ages.length; i++) {
            if (ages[i] < youngest) {
                youngest = ages[i];
            }
        }
        return youngest;
    }

    public static double findTallest(double[] heights) {
        double tallest = heights[0];
        for (int i = 1; i < heights.length; i++) {
            if (heights[i] > tallest) {
                tallest = heights[i];
            }
        }
        return tallest;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] friends = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[3];
        double[] heights = new double[3];

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter age of " + friends[i] + ": ");
            ages[i] = scanner.nextInt();
            System.out.print("Enter height of " + friends[i] + " in meters: ");
            heights[i] = scanner.nextDouble();
        }

        int youngest = findYoungest(ages);
        double tallest = findTallest(heights);

        System.out.println("\nThe youngest friend is:");
        for (int i = 0; i < 3; i++) {
            if (ages[i] == youngest) {
                System.out.println(friends[i] + " with age " + ages[i]);
            }
        }

        System.out.println("\nThe tallest friend is:");
        for (int i = 0; i < 3; i++) {
            if (heights[i] == tallest) {
                System.out.println(friends[i] + " with height " + heights[i] + " meters");
            }
        }

        scanner.close();
    }
}
