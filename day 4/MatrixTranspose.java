import java.util.Arrays;

public class MatrixTranspose {

    public static int[][] transposeMatrix(int[][] originalMatrix) {
        if (originalMatrix == null || originalMatrix.length == 0) {
            return new int[0][0];
        }
        int rows = originalMatrix.length;        
        int cols = originalMatrix[0].length;     

        int[][] transposedMatrix = new int[cols][rows];

        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                
                transposedMatrix[j][i] = originalMatrix[i][j];
            }
        }

        return transposedMatrix;
    }

    
    public static void printMatrix(int[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            System.out.println("[]");
            return;
        }

        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }

    public static void main(String[] args) {
        
        int[][] matrixA = {
            {1, 2},
            {3, 4},
            {5, 6}
        };

        System.out.println("Original Matrix (3x2):");
        printMatrix(matrixA);

        
        int[][] matrixATranspose = transposeMatrix(matrixA);

        System.out.println("\nTransposed Matrix (2x3):");
        printMatrix(matrixATranspose);
    }
}
