import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        double[] salaries = new double[10];
        double[] yearsOfService = new double[10];
        double[] bonus = new double[10];
        double[] newSalaries = new double[10];

        
        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        
        for (int i = 0; i < 10; i++) {
            System.out.println("Enter details for Employee " + (i + 1) + ":");

            
            System.out.print("Salary: ");
            double salary = scanner.nextDouble();
            if (salary <= 0) {
                System.out.println("Invalid salary. Please enter again.");
                i--; 
                continue;
            }

            
            System.out.print("Years of service: ");
            double years = scanner.nextDouble();
            if (years < 0) {
                System.out.println("Invalid years of service. Please enter again.");
                i--; 
                continue;
            }

            
            salaries[i] = salary;
            yearsOfService[i] = years;
        }

        
        for (int i = 0; i < 10; i++) {
            if (yearsOfService[i] > 5) {
                bonus[i] = salaries[i] * 0.05; 
            } else {
                bonus[i] = salaries[i] * 0.02; 
            }

            newSalaries[i] = salaries[i] + bonus[i];

            totalBonus += bonus[i];
            totalOldSalary += salaries[i];
            totalNewSalary += newSalaries[i];
        }

        
        System.out.println("\n--- Employee Salary Details ---");
        for (int i = 0; i < 10; i++) {
            System.out.println("Employee " + (i + 1) +
                    " | Old Salary: " + salaries[i] +
                    " | Bonus: " + bonus[i] +
                    " | New Salary: " + newSalaries[i]);
        }

        System.out.println("\n--- Company Totals ---");
        System.out.println("Total Old Salary: " + totalOldSalary);
        System.out.println("Total Bonus Payout: " + totalBonus);
        System.out.println("Total New Salary: " + totalNewSalary);

        scanner.close();
    }
}
