import java.util.Scanner;

public class DiagonalSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of square matrix (n): ");
        int n = sc.nextInt();
        int[][] matrix = new int[n][n];

        System.out.println("Enter matrix elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        int primarySum = 0;
        int secondarySum = 0;

        for (int i = 0; i < n; i++) {
            primarySum += matrix[i][i];             // Top-left to bottom-right
            secondarySum += matrix[i][n - 1 - i];   // Top-right to bottom-left
        }

        // Total sum without double-counting the center element when n is odd
        int totalUniqueSum = primarySum + secondarySum;
        if (n % 2 == 1) {
            totalUniqueSum -= matrix[n / 2][n / 2];
        }

        System.out.println("Primary Diagonal Sum: " + primarySum);
        System.out.println("Secondary Diagonal Sum: " + secondarySum);
        System.out.println("Total Diagonal Sum (unique elements): " + totalUniqueSum);

        sc.close();
    }
}
