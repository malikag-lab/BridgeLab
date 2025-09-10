import java.util.Scanner;

public class StudentGrades2D {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int number = scanner.nextInt();

        double[][] marks = new double[number][3]; // 0-Physics, 1-Chemistry, 2-Maths
        double[] percentages = new double[number];
        String[] grades = new String[number];
        String[] remarks = new String[number];

        for (int i = 0; i < number; i++) {
            System.out.println("\nEnter marks for Student " + (i + 1) + ":");

            for (int j = 0; j < 3; j++) {
                double mark;
                String subject = (j == 0) ? "Physics" : (j == 1) ? "Chemistry" : "Maths";

                do {
                    System.out.print(subject + ": ");
                    mark = scanner.nextDouble();
                    if (mark < 0) {
                        System.out.println("Invalid marks. Enter a positive value.");
                    }
                } while (mark < 0);

                marks[i][j] = mark;
            }

            double total = marks[i][0] + marks[i][1] + marks[i][2];
            percentages[i] = total / 3.0;

            double percent = percentages[i];

            if (percent >= 80) {
                grades[i] = "A";
                remarks[i] = "Level-4, above agency normalized standards";
            } else if (percent >= 70) {
                grades[i] = "B";
                remarks[i] = "Level-3, at agency normalized standards";
            } else if (percent >= 60) {
                grades[i] = "C";
                remarks[i] = "Level-2, below, but approaching agency normalized standards";
            } else if (percent >= 50) {
                grades[i] = "D";
                remarks[i] = "Level-1, well below agency normalized standards";
            } else if (percent >= 40) {
                grades[i] = "E";
                remarks[i] = "Level-1, too below agency normalized standards";
            } else {
                grades[i] = "R";
                remarks[i] = "Remedial Standards";
            }
        }

        System.out.println("\n--- Student Report ---");
        System.out.printf("%-10s %-10s %-10s %-12s %-8s %-50s\n",
                "Physics", "Chemistry", "Maths", "Percentage", "Grade", "Remarks");

        for (int i = 0; i < number; i++) {
            System.out.printf("%-10.2f %-10.2f %-10.2f %-12.2f %-8s %-50s\n",
                    marks[i][0], marks[i][1], marks[i][2],
                    percentages[i], grades[i], remarks[i]);
        }

        scanner.close();
    }
}
