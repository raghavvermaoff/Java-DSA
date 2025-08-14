public class bitwiseOddEven {
    public static void oddEven(int n){
        int bitMask = 1;
        if ((n & bitMask) == 0) {
            //even no
            System.out.println("even no");            
        } else {
            System.out.println("odd no");
        }
    }
    public static void main(String[] args) {
        oddEven(3);
        oddEven(11);
        oddEven(4);
    }
    
}
