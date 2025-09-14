
import java.util.Scanner;

public class MaxHandshakes {

    public static int calculateHandshakes(int n) {
        return (n * (n - 1)) / 2;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int students = scanner.nextInt();

        if (students < 2) {
            System.out.println("At least 2 students are required for a handshake.");
        } else {
            int maxHandshakes = calculateHandshakes(students);
            System.out.println("Maximum number of handshakes among " + students + " students is: " + maxHandshakes);
        }

        scanner.close();
    }
}
