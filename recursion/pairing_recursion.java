public class pairing_recursion {
    public static int pairing(int n) {
        if(n==1 || n==2){
            return n;
        }
        //choice
        //single
        int fnm1 = pairing(n-1);

        //pair
        int fnm2 = pairing(n-2);
        int pair_ways = (n-1) * fnm2;
        
        //totalways
        int totWays = fnm1 + pair_ways;
        return totWays;
    }
    
    public static void main(String[] args) {
        System.out.println(pairing(3));
    }
}
