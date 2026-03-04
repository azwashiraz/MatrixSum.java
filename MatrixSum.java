import java.util.Scanner;

public class MatrixSum {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of square matrix: ");
        int n = sc.nextInt();

        int[][] matrix = new int[n][n];

        System.out.println("Enter elements of matrix:");

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        // Row sums
        System.out.println("\nSum of Rows:");
        for(int i = 0; i < n; i++) {
            int rowSum = 0;
            for(int j = 0; j < n; j++) {
                rowSum += matrix[i][j];
            }
            System.out.println("Row " + (i+1) + " Sum = " + rowSum);
        }

        // Column sums
        System.out.println("\nSum of Columns:");
        for(int j = 0; j < n; j++) {
            int colSum = 0;
            for(int i = 0; i < n; i++) {
                colSum += matrix[i][j];
            }
            System.out.println("Column " + (j+1) + " Sum = " + colSum);
        }

        // Diagonal sums
        int forwardDiagonal = 0;
        int reverseDiagonal = 0;

        for(int i = 0; i < n; i++) {
            forwardDiagonal += matrix[i][i];
            reverseDiagonal += matrix[i][n - 1 - i];
        }

        System.out.println("\nForward Diagonal Sum = " + forwardDiagonal);
        System.out.println("Reverse Diagonal Sum = " + reverseDiagonal);

        sc.close();
    }
}