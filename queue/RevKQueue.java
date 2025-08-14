import java.util.*;

public class RevKQueue {
    public static Queue<Integer> modifyQueue(Queue<Integer> q, int k) {
        Stack<Integer> stack = new Stack<>();

        // Step 1: Push first k elements into stack
        for (int i = 0; i < k; i++)
            stack.push(q.poll());

        // Step 2: Enqueue stack elements back to queue
        while (!stack.isEmpty())
            q.add(stack.pop());

        // Step 3: Move remaining elements to back
        int size = q.size();
        for (int i = 0; i < size - k; i++)
            q.add(q.poll());

        return q;
    }

    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        for (int i = 10; i <= 100; i += 10)
            q.add(i);

        q = modifyQueue(q, 5);
        System.out.println("Modified Queue: " + q);
    }
}
