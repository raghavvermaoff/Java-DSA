public class diagonalTraversal2 {
    public static void printDiagonal(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        
        // Diagonals starting from the first row
        for (int k = 0; k < rows; k++) {
            for (int i = k, j = 0; i >= 0 && j < cols; i--, j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        
        // Diagonals starting from the last column
        for (int k = 1; k < cols; k++) {
            for (int i = rows - 1, j = k; i >= 0 && j < cols; i--, j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        int[][] matrix = {
            {5, 6, 7, 8},
            {1, 2, 3, 4},
            {9, 10, 11, 12},
            {13, 14, 15, 16},
            {17, 18, 19, 20}
        };
        
        printDiagonal(matrix);
    }
}
