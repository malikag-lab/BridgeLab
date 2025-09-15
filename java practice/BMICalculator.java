import java.util.Scanner;

public class BMICalculator {

    static String[] computeBMI(double weight, double heightCm) {
        double heightM = heightCm / 100.0; 
        double bmi = weight / (heightM * heightM);

        bmi = Math.round(bmi * 100.0) / 100.0;

        String status;
        if (bmi <= 18.4) status = "Underweight";
        else if (bmi <= 24.9) status = "Normal";
        else if (bmi <= 39.9) status = "Overweight";
        else status = "Obese";

        return new String[]{String.valueOf(weight), String.valueOf(heightCm),
                String.valueOf(bmi), status};
    }

    static String[][] processAll(double[][] data) {
        int n = data.length;
        String[][] results = new String[n][4]; 

        for (int i = 0; i < n; i++) {
            results[i] = computeBMI(data[i][0], data[i][1]);
        }
        return results;
    }

    static void display(String[][] results) {
        System.out.println("\n--- BMI Report ---");
        System.out.println("Person\tWeight(kg)\tHeight(cm)\tBMI\tStatus");
        System.out.println("-----------------------------------------------------");

        for (int i = 0; i < results.length; i++) {
            System.out.println((i + 1) + "\t" +
                    results[i][0] + "\t\t" +
                    results[i][1] + "\t\t" +
                    results[i][2] + "\t" +
                    results[i][3]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 10; 
        double[][] data = new double[n][2]; 

        System.out.println("Enter weight (kg) and height (cm) for " + n + " persons:");

        for (int i = 0; i < n; i++) {
            System.out.print("Person " + (i + 1) + " weight (kg): ");
            data[i][0] = sc.nextDouble();
            System.out.print("Person " + (i + 1) + " height (cm): ");
            data[i][1] = sc.nextDouble();
        }

        
        String[][] results = processAll(data);
        display(results);

        sc.close();
    }
}
