public class fibonacciRecursion {
    public static int series(int n){
        if (n==0 || n==1){
            return n;
        }

        int fibnm1 = series(n-1);
        int fibnm2 = series(n-2);
        int total = fibnm1 + fibnm2;
        return total;
        
    }

    public static void main(String[] args) {
        int n = 10;
        System.out.println(series(n));
    }
}
