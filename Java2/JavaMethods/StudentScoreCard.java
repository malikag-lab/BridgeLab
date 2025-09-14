import java.util.Random;
import java.util.Scanner;

public class StudentScoreCard
 {

    // Method to generate random marks for all students
    public static int[][] generateMarks(int n) {
        Random rand = new Random();
        int[][] marks = new int[n][3]; // PCM
        for (int i = 0; i < n; i++) {
            marks[i][0] = 10 + rand.nextInt(90); // Physics
            marks[i][1] = 10 + rand.nextInt(90); // Chemistry
            marks[i][2] = 10 + rand.nextInt(90); // Math
        }
        return marks;
    }

    // Method to calculate total, average, percentage
    public static double[][] calculateResults(int[][] marks) {
        int n = marks.length;
        double[][] results = new double[n][3]; // total, average, percentage
        for (int i = 0; i < n; i++) {
            int total = marks[i][0] + marks[i][1] + marks[i][2];
            double avg = total / 3.0;
            double percent = (total / 300.0) * 100;

            // Round to 2 digits
            avg = Math.round(avg * 100.0) / 100.0;
            percent = Math.round(percent * 100.0) / 100.0;

            results[i][0] = total;
            results[i][1] = avg;
            results[i][2] = percent;
        }
        return results;
    }

    // Method to display scorecard
    public static void displayScorecard(int[][] marks, double[][] results) {
        System.out.println("ID\tPhysics\tChemistry\tMaths\tTotal\tAverage\tPercentage");
        for (int i = 0; i < marks.length; i++) {
            System.out.println((i + 1) + "\t" + marks[i][0] + "\t" + marks[i][1] + "\t\t" + marks[i][2] +
                    "\t" + (int) results[i][0] + "\t" + results[i][1] + "\t" + results[i][2] + "%");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take number of students
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        // Generate marks
        int[][] marks = generateMarks(n);

        // Calculate results
        double[][] results = calculateResults(marks);

        // Display scorecard
        displayScorecard(marks, results);
    }
}
