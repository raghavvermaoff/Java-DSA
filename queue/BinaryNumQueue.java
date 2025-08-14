import java.util.*;

public class BinaryNumQueue {
    public static void generateBinary(int N) {
        Queue<String> q = new LinkedList<>();
        q.add("1");

        for (int i = 1; i <= N; i++) {
            String s = q.poll();
            System.out.print(s + " ");
            q.add(s + "0");
            q.add(s + "1");
        }
    }

    public static void main(String[] args) {
        int N = 10;
        generateBinary(N);
    }
}
