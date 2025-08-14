public class subarray_sum_prefixarray {
    public static int subarray(int a[]){
        int sum=0;
        int max=Integer.MIN_VALUE;
        int prefix[]=new int[a.length];

        prefix[0]=a[0];
        for (int i = 1; i < a.length; i++) {
            prefix[i]= prefix[i-1] + a[i];
            
        }

        
        for (int start = 0; start < a.length; start++) {
            for (int end=start; end<a.length; end++){
                sum = start==0 ? prefix[end] : prefix[end] - prefix[start-1];
                
                if (sum>max){
                max=sum;
            }
            }
        }return max;

    }

    public static void main(String[] args) {
        // int a[]={1, -2, 6, -1, 3};
        int a[]={2,4,6,8,10};
        System.out.print("sum of max sub-array: "+ subarray(a));
    }
}
