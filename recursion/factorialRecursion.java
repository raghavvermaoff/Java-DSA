public class factorialRecursion {
    public static int printFact(int n){
        if (n==1){
            return 1;
        }
        int ans = printFact(n-1);
        int total = n * ans;
        return total;
        
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println(printFact(n));
    }    
}
