import java.util.Scanner;

public class RowSumProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows and columns: ");
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] matrix = new int[rows][cols];

        System.out.println("Enter matrix elements:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < rows; i++) {
            int sum = 0;
            long product = 1; // Use long to prevent overflow on large products

            for (int j = 0; j < cols; j++) {
                sum += matrix[i][j];
                product *= matrix[i][j];
            }

            System.out.println("Row " + (i + 1) + " -> Sum: " + sum + ", Product: " + product);
        }

        sc.close();
    }
}
