public class max_subarray {
    public static void max(int a[]){
        int sum = 0;
        int temp=Integer.MIN_VALUE;
        for (int i = 0; i < a.length; i++) {
            for (int j = i; j < a.length; j++) {
                sum=0;
                for (int element = i; element <= j; element++) {
                    /*System.out.print(a[element]+" ");*/
                    sum+=a[element];
                }
                System.out.println(sum);
                temp=Math.max(temp, sum);
            }
            
        }
        System.out.print("sum of max sub-array: "+ temp);
    }

    public static void main(String[] args) {
        int a[]={-2,1,-3,4,-1,2,1,-5,4};
        max(a);
    }
    
}

//OR U SHOULD USE KADANE'S ALGO RATHER THAN BRUTE FORCE
