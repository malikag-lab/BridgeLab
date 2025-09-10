import java.util.Scanner;

public class StudentGradesWithRemarks {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int number = scanner.nextInt();

        int[][] marks = new int[number][3]; 
        double[] percentages = new double[number];
        String[] grades = new String[number];
        String[] remarks = new String[number];

        for (int i = 0; i < number; i++) {
            System.out.println("\nEnter marks for Student " + (i + 1) + ":");

            int physics, chemistry, maths;

            System.out.print("Physics: ");
            physics = scanner.nextInt();
            if (physics < 0) { System.out.println("Invalid marks. Enter positive value."); i--; continue; }

            System.out.print("Chemistry: ");
            chemistry = scanner.nextInt();
            if (chemistry < 0) { System.out.println("Invalid marks. Enter positive value."); i--; continue; }

            System.out.print("Maths: ");
            maths = scanner.nextInt();
            if (maths < 0) { System.out.println("Invalid marks. Enter positive value."); i--; continue; }

            marks[i][0] = physics;
            marks[i][1] = chemistry;
            marks[i][2] = maths;

            int total = physics + chemistry + maths;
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
            System.out.printf("%-10d %-10d %-10d %-12.2f %-8s %-50s\n",
                    marks[i][0], marks[i][1], marks[i][2],
                    percentages[i], grades[i], remarks[i]);
        }

        scanner.close();
    }
}
