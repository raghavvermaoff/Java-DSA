
import java.util.Arrays;

public class climbingStairs {

    //player can climb either 1 or 2 stairs at a time 
    //recursion - O(2^n)
    public static int countWaysRec(int n) {
        if (n == 0) {
            return 1;
        }
        if (n < 0) {
            return 0;
        }
        return countWaysRec(n - 1) + countWaysRec(n - 2);
    }

    // Memoization (DP) - O(n)
    public static int countWaysMem(int n, int ways[]) {
        if (n == 0) {
            return 1;
        }
        if (n < 0) {
            return 0;
        }

        if (ways[n] != -1) { //fib(n) is already calculated
            return ways[n];
        }

        ways[n] = countWaysMem(n - 1, ways) + countWaysMem(n - 2, ways);
        return ways[n];
    }

    //variation in climbing stairs - if player can climb 1 or 2 or 3 stairs at a time
    //same procedure like before in all methods dp, recursion but one more parameter will introduced
    // Memoization (DP) - O(n)
    public static int countWaysVariation(int n, int ways[]) {
        if (n == 0) {
            return 1;
        }
        if (n < 0) {
            return 0;
        }

        if (ways[n] != -1) { //fib(n) is already calculated
            return ways[n];
        }

        ways[n] = countWaysVariation(n - 1, ways) + countWaysVariation(n - 2, ways) + countWaysVariation(n - 3, ways);
        return ways[n];
    }

    // Tabulation (DP) method - O(n) - Linear
    public static int countWaysTab(int n) {
        int dp[] = new int[n + 1];
        dp[0] = 1;

        //tabulation loop
        for (int i = 1; i <= n; i++) {
            if (i == 1) {
                dp[i] = dp[i - 1] + 0;
            } else {
                dp[i] = dp[i - 1] + dp[i - 2];
            }

        }
        return dp[n]; //ans
    }

    public static void main(String[] args) {
        int n = 5; //n=3->3 & n=4->5 => 3+5 = 8
        System.out.println(countWaysRec(n));

        int ways[] = new int[n + 1];
        Arrays.fill(ways, -1);
        // System.out.println(countWaysMem(n, ways));

        System.out.println(countWaysVariation(n, ways));

        System.out.println(countWaysTab(n));
    }
}
