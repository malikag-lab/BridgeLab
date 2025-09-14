import java.util.Scanner;

public class BMICalculator {

    // Method to calculate BMI for all members
    public static void calculateBMI(double[][] data) {
        for (int i = 0; i < data.length; i++) {
            double weight = data[i][0]; // in kg
            double heightM = data[i][1] / 100.0; // convert cm to meters
            double bmi = weight / (heightM * heightM);
            data[i][2] = Math.round(bmi * 100.0) / 100.0; // round to 2 decimal places
        }
    }

    // Method to get BMI status
    public static String[] getStatus(double[][] data) {
        String[] status = new String[data.length];
        for (int i = 0; i < data.length; i++) {
            double bmi = data[i][2];
            if (bmi < 18.4) status[i] = "Underweight";
            else if (bmi < 24.9) status[i] = "Normal";
            else if (bmi < 39.9) status[i] = "Overweight";
            else status[i] = "Obese";
        }
        return status;
    }

    // Method to display results
    public static void display(double[][] data, String[] status) {
        System.out.println("Weight(kg)\tHeight(cm)\tBMI\tStatus");
        for (int i = 0; i < data.length; i++) {
            System.out.println(data[i][0] + "\t\t" + data[i][1] + "\t\t" + data[i][2] + "\t" + status[i]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] data = new double[10][3]; // 10 members, columns: weight, height, BMI

        // Input weight and height
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter weight (kg) of person " + (i + 1) + ": ");
            data[i][0] = sc.nextDouble();
            System.out.print("Enter height (cm) of person " + (i + 1) + ": ");
            data[i][1] = sc.nextDouble();
        }

        // Calculate BMI
        calculateBMI(data);

        // Determine BMI status
        String[] status = getStatus(data);

        // Display results
        display(data, status);
    }
}
