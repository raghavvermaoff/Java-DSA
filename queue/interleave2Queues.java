
import java.util.*;

public class interleave2Queues {
    public static void interleave(Queue<Integer> queue){
        int n = queue.size()/2;
        Queue<Integer> temp = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            temp.add(queue.remove());    
        }

        while (!temp.isEmpty()) {
            queue.add(temp.remove());
            queue.add(queue.remove());
        }
    }

    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);     
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        q.add(8);
        q.add(9);
        q.add(10);
        
        interleave(q);

        while (!q.isEmpty()) { 
            System.out.print(q.peek()+" ");
            q.remove();
        }
    }
}
