import java.util.Stack;

public class LLpallindromeStack {

    static boolean isPalindrome(Node head){
        boolean isplain = true;
        Stack<Integer> s = new Stack<>();
        Node temp = head;
        while (temp!=null) { 
            s.push(temp.data);
            temp = temp.ptr;
        }
        temp = head;
        while (temp!=null) {
            if (temp.data != s.pop()) {
                isplain = false;
                break;
            }
            else{
                isplain = true;
            }
            temp = temp.ptr;
        }
        return isplain;
    }


    public static void main(String[] args) {
        Node one = new Node(1);
        Node two = new Node(2);
        Node three = new Node(3);
        Node four = new Node(4);
        Node five = new Node(3);
        Node six = new Node(2);
        Node seven = new Node(1);

        one.ptr = two;
        two.ptr = three;
        three.ptr = four;
        four.ptr = five;
        five.ptr = six;
        six.ptr = seven;

        boolean condition = isPalindrome(one);
        System.out.println(condition);


    }
}
class Node{
    int data;
    Node ptr;

    Node(int d){
        this.data = d;
        this.ptr = null;
    }
}