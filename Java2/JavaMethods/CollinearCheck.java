import java.util.Scanner;

public class CollinearCheck {

    // Method to check collinearity using slope formula
    public static boolean isCollinearSlope(double x1, double y1, double x2, double y2, double x3, double y3) {
        double slopeAB = (y2 - y1) / (x2 - x1);
        double slopeBC = (y3 - y2) / (x3 - x2);
        double slopeAC = (y3 - y1) / (x3 - x1);
        return (slopeAB == slopeBC && slopeBC == slopeAC);
    }

    // Method to check collinearity using area of triangle
    public static boolean isCollinearArea(double x1, double y1, double x2, double y2, double x3, double y3) {
        double area = 0.5 * (x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2));
        return area == 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input points
        System.out.print("Enter x1 y1: ");
        double x1 = sc.nextDouble(), y1 = sc.nextDouble();
        System.out.print("Enter x2 y2: ");
        double x2 = sc.nextDouble(), y2 = sc.nextDouble();
        System.out.print("Enter x3 y3: ");
        double x3 = sc.nextDouble(), y3 = sc.nextDouble();

        // Check with slope method
        boolean colSlope = isCollinearSlope(x1, y1, x2, y2, x3, y3);
        System.out.println("Collinear (Slope Method)? " + colSlope);

        // Check with area method
        boolean colArea = isCollinearArea(x1, y1, x2, y2, x3, y3);
        System.out.println("Collinear (Area Method)? " + colArea);
    }
}
