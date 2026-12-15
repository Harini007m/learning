import java.util.Scanner;

public class EmployeeSalaryCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Basic Salary: ");
        double basicSalary = sc.nextDouble();

        double hra = 0.20 * basicSalary;
        double da = 0.10 * basicSalary;
        double grossSalary = basicSalary + hra + da;

        System.out.println("\n--- Salary Breakdown ---");
        System.out.println("Basic Salary : " + basicSalary);
        System.out.println("HRA (20%)    : " + hra);
        System.out.println("DA (10%)     : " + da);
        System.out.println("Gross Salary : " + grossSalary);

        sc.close();
    }
}
