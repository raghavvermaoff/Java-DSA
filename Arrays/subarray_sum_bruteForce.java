public class subarray_sum_bruteForce {
    public static int subarray(int a[]){
        int sum=0;
        int max=Integer.MIN_VALUE;
        for (int start = 0; start < a.length; start++) {
            for (int end=start; end<a.length; end++){
                sum=0;
                for (int i=start; i<=end; i++){
                    sum+=a[i];
                    // System.out.print("sum: "+sum);
                }
                System.out.println(sum);
                if (sum>max){
                max=sum;
            }
            }
        }return max;

    }

    public static void main(String[] args) {
        int a[]={2,4,6,8,10};
        System.out.print("sum of max sub-array: "+ subarray(a));
    }
    
}
