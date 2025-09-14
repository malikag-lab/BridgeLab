import java.util.Random;

public class MatrixOperations {

    // Create a random matrix
    public static int[][] createMatrix(int rows, int cols) {
        Random rand = new Random();
        int[][] matrix = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = rand.nextInt(10); // random 0–9
            }
        }
        return matrix;
    }

    // Add two matrices
    public static int[][] add(int[][] A, int[][] B) {
        int rows = A.length, cols = A[0].length;
        int[][] C = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                C[i][j] = A[i][j] + B[i][j];
            }
        }
        return C;
    }

    // Subtract two matrices
    public static int[][] subtract(int[][] A, int[][] B) {
        int rows = A.length, cols = A[0].length;
        int[][] C = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                C[i][j] = A[i][j] - B[i][j];
            }
        }
        return C;
    }

    // Multiply two matrices
    public static int[][] multiply(int[][] A, int[][] B) {
        int rows = A.length, cols = B[0].length, n = B.length;
        int[][] C = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                for (int k = 0; k < n; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        return C;
    }

    // Transpose of matrix
    public static int[][] transpose(int[][] A) {
        int rows = A.length, cols = A[0].length;
        int[][] T = new int[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                T[j][i] = A[i][j];
            }
        }
        return T;
    }

    // Determinant of 2x2
    public static int determinant2x2(int[][] A) {
        return A[0][0] * A[1][1] - A[0][1] * A[1][0];
    }

    // Determinant of 3x3
    public static int determinant3x3(int[][] A) {
        return A[0][0]*(A[1][1]*A[2][2] - A[1][2]*A[2][1])
             - A[0][1]*(A[1][0]*A[2][2] - A[1][2]*A[2][0])
             + A[0][2]*(A[1][0]*A[2][1] - A[1][1]*A[2][0]);
    }

    // Inverse of 2x2
    public static double[][] inverse2x2(int[][] A) {
        double det = determinant2x2(A);
        if (det == 0) return null;
        double[][] inv = {
            { A[1][1]/det, -A[0][1]/det },
            { -A[1][0]/det, A[0][0]/det }
        };
        return inv;
    }

    // Inverse of 3x3
    public static double[][] inverse3x3(int[][] A) {
        double det = determinant3x3(A);
        if (det == 0) return null;

        double[][] inv = new double[3][3];
        inv[0][0] =  (A[1][1]*A[2][2] - A[1][2]*A[2][1]) / det;
        inv[0][1] = -(A[0][1]*A[2][2] - A[0][2]*A[2][1]) / det;
        inv[0][2] =  (A[0][1]*A[1][2] - A[0][2]*A[1][1]) / det;
        inv[1][0] = -(A[1][0]*A[2][2] - A[1][2]*A[2][0]) / det;
        inv[1][1] =  (A[0][0]*A[2][2] - A[0][2]*A[2][0]) / det;
        inv[1][2] = -(A[0][0]*A[1][2] - A[0][2]*A[1][0]) / det;
        inv[2][0] =  (A[1][0]*A[2][1] - A[1][1]*A[2][0]) / det;
        inv[2][1] = -(A[0][0]*A[2][1] - A[0][1]*A[2][0]) / det;
        inv[2][2] =  (A[0][0]*A[1][1] - A[0][1]*A[1][0]) / det;
        return inv;
    }

    // Display matrix
    public static void display(int[][] A) {
        for (int[] row : A) {
            for (int val : row) {
                System.out.print(val + "\t");
            }
            System.out.println();
        }
    }

    // Display double matrix
    public static void display(double[][] A) {
        for (double[] row : A) {
            for (double val : row) {
                System.out.printf("%.2f\t", val);
            }
            System.out.println();
        }
    }

    // Main
    public static void main(String[] args) {
        int[][] A = createMatrix(2, 2);
        int[][] B = createMatrix(2, 2);

        System.out.println("Matrix A:");
        display(A);
        System.out.println("Matrix B:");
        display(B);

        System.out.println("A + B:");
        display(add(A, B));

        System.out.println("A - B:");
        display(subtract(A, B));

        System.out.println("A * B:");
        display(multiply(A, B));

        System.out.println("Transpose of A:");
        display(transpose(A));

        System.out.println("Determinant of A (2x2): " + determinant2x2(A));
        double[][] invA = inverse2x2(A);
        if (invA != null) {
            System.out.println("Inverse of A:");
            display(invA);
        } else {
            System.out.println("Matrix A has no inverse.");
        }
    }
}
