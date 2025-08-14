public class RatInaMaze {
    public static void recursion(int x, int y, int mat[][], int n, String curr){
        if (x<0 || y<0 || x==n || y==n || mat[x][y]==0) {
            return;
        }
        if (x==n-1 && y==n-1) {
            System.out.println(curr);
        }
        mat[x][y] = 0; //block

        recursion(x+1, y, mat, n, curr+'D');
        recursion(x, y-1, mat, n, curr+'L');
        recursion(x, y+1, mat, n, curr+'R');
        recursion(x-1, y, mat, n, curr+'U');

        mat[x][y] = 1; //unblock - backtrack
    }

    public static void main(String[] args) {
        int n = 4;
        // int mat[][] = new int[n][n];
        int mat[][]  = {{1,0,0,0},{1,1,0,1},{0,1,1,0},{0,1,1,1}};
        recursion(0, 0, mat, n, "");
    }
}
