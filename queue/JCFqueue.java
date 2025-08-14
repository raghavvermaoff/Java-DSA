import java.util.*;

public class JCFqueue {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>(); // or ArrayDeque
        Queue<Integer> Q = new ArrayDeque<>();
        q.add(1);
        q.add(2);
        q.add(3);

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }    
}
