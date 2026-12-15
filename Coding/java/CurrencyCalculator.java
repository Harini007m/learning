import java.util.Scanner;

public class CurrencyCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the amount (₹): ");
        int amount = sc.nextInt();

        int[] notes = {500, 200, 100, 50, 20, 10};

        System.out.println("\n--- Currency Breakdown ---");
        for (int note : notes) {
            int count = amount / note;
            amount = amount % note;
            System.out.println("₹" + note + " notes : " + count);
        }

        System.out.println("Remaining amount : ₹" + amount);

        sc.close();
    }
}
