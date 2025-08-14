import java.util.Stack;
public class decodeString {
    public static String encodeString(String s){
        Stack<StringBuilder> stringStack = new Stack<>();
        Stack<Integer> countStack = new Stack<>();
        StringBuilder curr_str = new StringBuilder();
        int k=0;

        for (char ch : s.toCharArray()){
            if (Character.isDigit(ch)) {
                k = k *10 + (ch - '0');
            } else if (ch == '[') {
                stringStack.push(curr_str);
                countStack.push(k);
                k=0;
                curr_str = new StringBuilder();
            }
            else if (ch == ']') {
                StringBuilder decoded = stringStack.pop();
                int repeatTimes = countStack.pop();
                for (int i = 0; i < repeatTimes; i++) {
                    decoded.append(curr_str);
                }
                curr_str = decoded;
            } else {
                curr_str.append(ch);
            }
        }
        return curr_str.toString();
    }
    public static void main(String[] args) {
        System.out.println(encodeString("2[cv]"));
        System.out.println(encodeString("3[b2[v]]L"));
    }
}