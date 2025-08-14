public class sumRecursion {
    public static int printSum(int n){
        if (n==1){
            return 1;
        }
        int ans = printSum(n-1);
        int total = n + ans;
        return total;
        
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println(printSum(n));
    }
}
