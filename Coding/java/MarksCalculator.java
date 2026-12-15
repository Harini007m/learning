import java.util.Scanner;

public class MarksCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double total = 0;

        System.out.println("Enter marks for 5 subjects (out of 100):");
        for (int i = 1; i <= 5; i++) {
            System.out.print("Subject " + i + ": ");
            total += sc.nextDouble();
        }

        double average = total / 5.0;
        double percentage = (total / 500.0) * 100;

        System.out.println("\n--- Result ---");
        System.out.println("Total Marks : " + total + " / 500");
        System.out.println("Average     : " + average);
        System.out.println("Percentage  : " + percentage + "%");

        sc.close();
    }
}
