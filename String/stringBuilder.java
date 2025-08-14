public class stringBuilder {
    public static void main(String args[]) {
        StringBuilder sb = new StringBuilder("");
        for (char ch = 'a'; ch <='z'; ch++) {
            sb.append(ch);
            
        }
        System.out.println(sb);
    }
}
///time complex- O(26)
// if we use string on same code then time compplex-- O(26 * n^2)