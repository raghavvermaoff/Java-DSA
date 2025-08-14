import java.util.PriorityQueue;

public class PQwithObjects {
    static class Student implements Comparable<Student>{
        String name;
        int rank;

        public Student(String name, int rank){
            this.name = name;
            this.rank = rank;
        }

        @Override
        public int compareTo(Student s2){
            return this.rank - s2.rank;
            // return s2.rank - this.rank;  // reversed version (max-heap)
        }
    }

    public static void main(String[] args) {
        PriorityQueue<Student> pq = new PriorityQueue<>();

        pq.add(new Student("A", 4)); // O(logn)
        pq.add(new Student("B", 5));
        pq.add(new Student("C", 2));

        while (!pq.isEmpty()) {
            System.out.println(pq.peek().name +" -> " + pq.peek().rank); // O(1)
            pq.remove(); // O(logn)
        }
    }
}
