public class stringConversion {

    // Step 1: LCS function (bottom-up DP)
    public static int lcs(String str1, String str2) {
        int n = str1.length();
        int m = str2.length();
        int dp[][] = new int[n + 1][m + 1];

        // Bottom-up LCS table fill
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[n][m];
    }

    // Step 2: String conversion using LCS
    public static void stringConversion(String str1, String str2) {
        int lcsLen = lcs(str1, str2);
        int deletions = str1.length() - lcsLen;
        int insertions = str2.length() - lcsLen;

        System.out.println("Minimum deletions = " + deletions);
        System.out.println("Minimum insertions = " + insertions);
    }

    public static void main(String[] args) {
        String str1 = "pear";
        String str2 = "sea";

        stringConversion(str1, str2); // Expected: 2 deletions, 1 insertion
    }
}
