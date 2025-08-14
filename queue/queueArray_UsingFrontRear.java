public class queueArray_UsingFrontRear {
    static class Queue {
        int arr[];
        int size;
        int front;
        int rear;

        Queue(int n){
            arr = new int[n];
            size = n;
            front = 0;
            rear = -1;
        }

        public boolean isEmpty() {
            return front > rear;
        }

        // Add
        public void add(int data){
            if (rear == size - 1) {
                System.out.println("Queue is full");
                return;
            }
            rear++;
            arr[rear] = data;
        }

        // Remove
        public int remove(){
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            int result = arr[front];
            front++;
            return result;
        }

        // Peek
        public int peek(){
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            return arr[front];
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue(5);
        q.add(1);
        q.add(2);
        q.add(3);

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }
}
