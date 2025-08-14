public class fibonacciDP{
    // Recursion method  O(exponential) - O(2^n)
    // public static int fib(int n){
    //     if (n == 0 || n == 1) {
    //         return n;
    //     }
    //     return fib(n-1) + fib(n-2);
    // }

    // public static void main(String[] args) {
    //     int n = 5;
    //     System.out.println(fib(n));
    // }

    // Memoization (DP) method - O(n)
    public static int fibMemoization(int n, int f[]){
        if (n == 0 || n == 1) {
            return n;
        }

        if (f[n] != 0) { //fib(n) is already calculated
            return f[n];
        }

        f[n] = fibMemoization(n-1, f) + fibMemoization(n-2, f);
        return f[n];
    }

    // Tabulation (DP) method - O(n) - Linear
    public static int fibTabulation(int n){
        int dp[] = new int[n+1];
        dp[0] = 0;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i-1] + dp[i-2];
        }
        return dp[n]; //ans
    }

    public static void main(String[] args) {
        int n = 5;
        int f[] = new int[n+1];
        System.out.println(fibMemoization(n,f));
        System.out.println(fibTabulation(n));
    }
}