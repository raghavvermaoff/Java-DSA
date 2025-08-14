import java.util.*;
public class KthLargestOdd {
    static int kthLargestOdd(int L, int R, int K) {
        List<Integer> odds = new ArrayList<>();

        // Collect all odd numbers between L and R
        for (int i = L; i <= R; i++) {
            if (i % 2 != 0) {
                odds.add(i);
            }
        }

        // If not enough odd numbers
        if (odds.size() < K) {
            return 0;
        }

        // Sort in descending order
        Collections.sort(odds, Collections.reverseOrder());

        // Return Kth largest (0-based index K-1)
        return odds.get(K - 1);
    }

    public static void main(String[] args) {
        int L = -3, R = 3, K = 1;
        System.out.println(kthLargestOdd(L, R, K));  // Output: 3

        L = 5; R = 11; K = 2;
        System.out.println(kthLargestOdd(L, R, K));  // Output: 9
    }
}
