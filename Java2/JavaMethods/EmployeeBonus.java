import java.util.Random;

public class EmployeeBonus {

    // Generate salary and years of service for 10 employees
    public static int[][] generateData() {
        Random rand = new Random();
        int[][] data = new int[10][2]; // [salary, years]

        for (int i = 0; i < 10; i++) {
            int salary = 10000 + rand.nextInt(90000); // 5-digit salary
            int years = 1 + rand.nextInt(10); // years between 1 and 10
            data[i][0] = salary;
            data[i][1] = years;
        }
        return data;
    }

    // Calculate new salary and bonus
    public static double[][] calculateBonus(int[][] data) {
        double[][] result = new double[10][2]; // [bonus, new salary]

        for (int i = 0; i < 10; i++) {
            int salary = data[i][0];
            int years = data[i][1];

            double bonus;
            if (years > 5) {
                bonus = salary * 0.05;
            } else {
                bonus = salary * 0.02;
            }

            double newSalary = salary + bonus;
            result[i][0] = bonus;
            result[i][1] = newSalary;
        }
        return result;
    }

    // Display table with totals
    public static void displayResults(int[][] data, double[][] result) {
        double totalOld = 0, totalNew = 0, totalBonus = 0;

        System.out.printf("%-5s %-10s %-8s %-10s %-12s %-12s%n",
                "ID", "Salary", "Years", "Bonus", "New Salary", "Total Bonus");

        for (int i = 0; i < 10; i++) {
            int salary = data[i][0];
            int years = data[i][1];
            double bonus = result[i][0];
            double newSalary = result[i][1];

            totalOld += salary;
            totalNew += newSalary;
            totalBonus += bonus;

            System.out.printf("%-5d %-10d %-8d %-10.2f %-12.2f %-12.2f%n",
                    (i + 1), salary, years, bonus, newSalary, bonus);
        }

        System.out.println("------------------------------------------------------------");
        System.out.printf("TOTAL  %-10.2f %-8s %-10.2f %-12.2f %-12.2f%n",
                totalOld, "", totalBonus, totalNew, totalBonus);
    }

    public static void main(String[] args) {
        int[][] data = generateData();
        double[][] result = calculateBonus(data);
        displayResults(data, result);
    }
}
