
public class maxBalancedString {

    static int BalancedPartition(String str, int n) {
        if (n == 0)
            return 0;

        int r = 0, l = 0;   // Counters for R and L
        int ans = 0;        // Final answer

        for (int i = 0; i < n; i++) {
            if (str.charAt(i) == 'R') {
                r++;
            } else if (str.charAt(i) == 'L') {
                l++;
            }

            if (r == l) {
                ans++;  // Whenever counts match, it's a balanced substring
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        String str = "LRRRRLLRLLRL";
        int n = str.length();
        System.out.print(BalancedPartition(str, n) + "\n");  // Output: 2
    }
}

