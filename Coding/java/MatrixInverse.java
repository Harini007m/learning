import java.util.Scanner;

public class MatrixInverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of square matrix (n): ");
        int n = sc.nextInt();

        double[][] aug = new double[n][2 * n];

        System.out.println("Enter matrix elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                aug[i][j] = sc.nextDouble();
            }
            aug[i][i + n] = 1.0;
        }

        for (int i = 0; i < n; i++) {
            int pivot = i;
            for (int r = i + 1; r < n; r++) {
                if (Math.abs(aug[r][i]) > Math.abs(aug[pivot][i])) {
                    pivot = r;
                }
            }

            double[] temp = aug[i];
            aug[i] = aug[pivot];
            aug[pivot] = temp;

            if (aug[i][i] == 0) {
                System.out.println("Inverse does not exist (Determinant is 0).");
                sc.close();
                return;
            }

            double div = aug[i][i];
            for (int j = 0; j < 2 * n; j++) {
                aug[i][j] /= div;
            }

            for (int r = 0; r < n; r++) {
                if (r != i) {
                    double factor = aug[r][i];
                    for (int j = 0; j < 2 * n; j++) {
                        aug[r][j] -= factor * aug[i][j];
                    }
                }
            }
        }

        System.out.println("Inverse Matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = n; j < 2 * n; j++) {
                System.out.printf("%.2f\t", aug[i][j]);
            }
            System.out.println();
        }

        sc.close();
    }
}
