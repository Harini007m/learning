import java.util.Scanner;

public class SimpleInterestCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal Amount (P): ");
        double principal = sc.nextDouble();

        System.out.print("Enter Time in years (N): ");
        double time = sc.nextDouble();

        System.out.print("Enter Rate of Interest (R): ");
        double rate = sc.nextDouble();

        double simpleInterest = (principal * time * rate) / 100;

        System.out.println("Simple Interest (SI) = " + simpleInterest);

        sc.close();
    }
}
