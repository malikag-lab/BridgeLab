import java.util.Random;
import java.util.Scanner;

public class StudentScorecard {

    static int[][] generateScores(int n) {
        Random rand = new Random();
        int[][] scores = new int[n][3]; 

        for (int i = 0; i < n; i++) {
            scores[i][0] = rand.nextInt(90) + 10; 
            scores[i][1] = rand.nextInt(90) + 10; 
            scores[i][2] = rand.nextInt(90) + 10;
        }
        return scores;
    }

    static double[][] calculateResults(int[][] scores) {
        int n = scores.length;
        double[][] results = new double[n][3]; 

        for (int i = 0; i < n; i++) {
            int total = scores[i][0] + scores[i][1] + scores[i][2];
            double average = total / 3.0;
            double percentage = (total / 300.0) * 100;
            average = Math.round(average * 100.0) / 100.0;
            percentage = Math.round(percentage * 100.0) / 100.0;

            results[i][0] = total;
            results[i][1] = average;
            results[i][2] = percentage;
        }
        return results;
    }

    static String[][] calculateGrades(double[][] results) {
        int n = results.length;
        String[][] gradeRemarks = new String[n][2]; 

        for (int i = 0; i < n; i++) {
            double percent = results[i][2];

            if (percent >= 80) {
                gradeRemarks[i][0] = "A";
                gradeRemarks[i][1] = "Level-4, above agency normalized standards";
            } else if (percent >= 70) {
                gradeRemarks[i][0] = "B";
                gradeRemarks[i][1] = "Level-3, at agency normalized standards";
            } else if (percent >= 60) {
                gradeRemarks[i][0] = "C";
                gradeRemarks[i][1] = "Level-2, below, but approaching agency normalized standards";
            } else if (percent >= 50) {
                gradeRemarks[i][0] = "D";
                gradeRemarks[i][1] = "Level-1, well below agency normalized standards";
            } else if (percent >= 40) {
                gradeRemarks[i][0] = "E";
                gradeRemarks[i][1] = "Level-1, too below agency normalized standards";
            } else {
                gradeRemarks[i][0] = "R";
                gradeRemarks[i][1] = "Remedial Standards";
            }
        }
        return gradeRemarks;
    }

    static void displayScorecard(int[][] scores, double[][] results, String[][] gradeRemarks) {
        System.out.println("\n--- Student Scorecard ---");
        System.out.println("Stu\tPhysics\tChemistry\tMaths\tTotal\tAverage\t%\tGrade\tRemarks");
        System.out.println("-------------------------------------------------------------------------------------------------------");

        for (int i = 0; i < scores.length; i++) {
            System.out.println((i + 1) + "\t" +
                    scores[i][0] + "\t" +
                    scores[i][1] + "\t\t" +
                    scores[i][2] + "\t" +
                    (int)results[i][0] + "\t" +
                    results[i][1] + "\t" +
                    results[i][2] + "\t" +
                    gradeRemarks[i][0] + "\t" +
                    gradeRemarks[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        int[][] scores = generateScores(n);
        double[][] results = calculateResults(scores);

        String[][] gradeRemarks = calculateGrades(results);

        displayScorecard(scores, results, gradeRemarks);

        sc.close();
    }
}
