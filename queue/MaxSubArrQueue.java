import java.util.*;

public class MaxSubArrQueue {
    public static List<Integer> maxSubarrays(int[] arr, int k) {
        Deque<Integer> dq = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            // Remove elements out of window
            while (!dq.isEmpty() && dq.peekFirst() <= i - k)
                dq.pollFirst();

            // Remove smaller elements from back
            while (!dq.isEmpty() && arr[dq.peekLast()] < arr[i])
                dq.pollLast();

            dq.addLast(i);

            // Window formed
            if (i >= k - 1)
                result.add(arr[dq.peekFirst()]);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 4, 5, 2, 3, 6};
        int k = 3;
        System.out.println("Max in each window: " + maxSubarrays(arr, k));
        // Output: [3, 3, 4, 5, 5, 5, 6]
    }
}
