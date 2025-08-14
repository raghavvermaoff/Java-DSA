public class transposeOfMatrix {
    public static void transpose(int arr[][], int row, int col){
        //original matrix
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        
        //transpose matrix
        int[][] new_transposed = new int[col][row];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                new_transposed[j][i] = arr[i][j];
               
            }
        }

        //print new_transposed matrix
        for (int i = 0; i < new_transposed.length; i++) {
            for (int j = 0; j < new_transposed[0].length; j++) {
                System.out.print(new_transposed[i][j]+" ");
            }
            System.out.println();
        }
        
    }
    
    public static void main(String[] args) {
        int arr[][] =  {{4,7,8},{8,8,7}};
        int row=arr.length;
        int col=arr[0].length;
        transpose(arr,row,col);
    }
}
