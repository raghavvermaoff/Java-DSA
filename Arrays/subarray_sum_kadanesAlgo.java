public class subarray_sum_kadanesAlgo {
    public static void kadanes(int a[]){
        int ms= Integer.MIN_VALUE;
        int cs=0;
    
        for (int i=0; i<a.length; i++){
            cs+=a[i];
            if (cs<0){
                cs=0;
            }
            ms= Math.max(cs, ms);
        }
        System.out.println("max sub array sum is: "+ ms);

    }

    public static void main(String[] args) {
        int a[]={-2, -3, 4, -1, -2, 1, 5, -3};
        kadanes(a);
        
    }
    
    
}
