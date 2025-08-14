import java.util.Deque;
import java.util.LinkedList;

public class StackQueueUsingDeque {

    // Queue implementation using Deque (FIFO)
    public static class QueueUsingDeque {
        private Deque<Integer> deque = new LinkedList<>();

        public void enqueue(int item) {
            deque.addLast(item);
        }

        public int dequeue() {
            if (deque.isEmpty()) {
                throw new RuntimeException("Queue is empty");
            }
            return deque.removeFirst();
        }

        public int peek() {
            if (deque.isEmpty()) {
                throw new RuntimeException("Queue is empty");
            }
            return deque.getFirst();
        }

        public boolean isEmpty() {
            return deque.isEmpty();
        }

        public int size() {
            return deque.size();
        }

        public String toString() {
            return deque.toString();
        }
    }

    // Stack implementation using Deque (LIFO)
    public static class StackUsingDeque {
        private Deque<Integer> deque = new LinkedList<>();

        public void push(int item) {
            deque.addFirst(item);
        }

        public int pop() {
            if (deque.isEmpty()) {
                throw new RuntimeException("Stack is empty");
            }
            return deque.removeFirst();
        }

        public int peek() {
            if (deque.isEmpty()) {
                throw new RuntimeException("Stack is empty");
            }
            return deque.getFirst();
        }

        public boolean isEmpty() {
            return deque.isEmpty();
        }

        public int size() {
            return deque.size();
        }

        public String toString() {
            return deque.toString();
        }
    }

    // Main method to test both
    public static void main(String[] args) {
        QueueUsingDeque queue = new QueueUsingDeque();
        StackUsingDeque stack = new StackUsingDeque();

        System.out.println("Queue operations:");
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        System.out.println("Queue: " + queue);
        System.out.println("Dequeue: " + queue.dequeue());
        System.out.println("Queue after dequeue: " + queue);
        System.out.println("Peek: " + queue.peek());

        System.out.println("\nStack operations:");
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Stack: " + stack);
        System.out.println("Pop: " + stack.pop());
        System.out.println("Stack after pop: " + stack);
        System.out.println("Peek: " + stack.peek());
    }
}
