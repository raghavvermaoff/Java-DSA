import java.util.PriorityQueue;

public class priorityQueue {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

    /* for reverse order of priority use Comparators.reverse order
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
     */

        pq.add(30); // O(logn)
        pq.add(10);
        pq.add(20);

        while (!pq.isEmpty()) {
            System.out.println(pq.peek()); // O(1)
            pq.remove(); // O(logn)
        }
    }
}
