public class diagonalTraversal {
    public static void printDiagonal(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        
        // Traverse each diagonal that starts from the first column
        for (int rowStart = 0; rowStart < rows; rowStart++) {
            int i = rowStart;
            int j = 0;
            while (i >= 0 && j < cols) {
                System.out.print(matrix[i][j] + " ");
                i--;
                j++;
            }
            System.out.println();
        }
        
        // Traverse each diagonal that starts from the last row
        for (int colStart = 1; colStart < cols; colStart++) {
            int i = rows - 1;
            int j = colStart;
            while (i >= 0 && j < cols) {
                System.out.print(matrix[i][j] + " ");
                i--;
                j++;
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        int[][] matrix = {
            {1,2,3},
            {4,5,6},
            {7,8,9},
        };
        
        printDiagonal(matrix);
    }
}
