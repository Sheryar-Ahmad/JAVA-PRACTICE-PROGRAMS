public class OptimizedMatrixMultiplication {

    public static int[][] multiply(int[][] matrixA, int[][] matrixB) {
        int rowsA = matrixA.length;
        int colsA = matrixA[0].length;
        int colsB = matrixB[0].length;

        if (colsA != matrixB.length) {
            throw new IllegalArgumentException("Matrix A columns must match Matrix B rows.");
        }

        int[][] result = new int[rowsA][colsB];

        for (int i = 0; i < rowsA; i++) {
            int[] rowA = matrixA[i];
            int[] rowResult = result[i];

            for (int k = 0; k < colsA; k++) {
                int scalarA = rowA[k];       // Cache this value in a register
                int[] rowB = matrixB[k];     // Grab the entire row once

            
                for (int j = 0; j < colsB; j++) {
                    rowResult[j] += scalarA * rowB[j];
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] a = {
            {1, 2, 3},
            {4, 5, 6}
        };

        int[][] b = {
            {7, 8},
            {9, 10},
            {11, 12}
        };

        int[][] product = multiply(a, b);

        System.out.println("Result Matrix:");
        for (int[] row : product) {
            for (int value : row) {
                System.out.print(value + "\t");
            }
            System.out.println();
        }
    }
              }
