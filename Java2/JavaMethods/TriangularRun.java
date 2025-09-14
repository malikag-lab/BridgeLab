

import java.util.Scanner;

import java.util.Scanner;

public class TriangularRun {

    public static double calculateRounds(double side1, double side2, double side3, double distanceMeters) {
        double perimeter = side1 + side2 + side3;
        return distanceMeters / perimeter;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter side 1 of the triangular park (meters): ");
        double side1 = scanner.nextDouble();

        System.out.print("Enter side 2 of the triangular park (meters): ");
        double side2 = scanner.nextDouble();

        System.out.print("Enter side 3 of the triangular park (meters): ");
        double side3 = scanner.nextDouble();

        double totalDistance = 5000; 
        double rounds = calculateRounds(side1, side2, side3, totalDistance);

        System.out.printf("The athlete needs to complete %.2f rounds to cover 5 km.\n", rounds);

        scanner.close();
    }
}
