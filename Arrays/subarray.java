public class subarray {
    public static void subarray(int a[]){
        int temp=0;
        for (int start = 0; start < a.length; start++) {
            for (int end=start; end<a.length; end++){
                for (int i=start; i<=end; i++){
                    System.out.print(a[i]+" ");
                }System.out.println();
            }System.out.println();
            
        }
    }

    public static void main(String[] args) {
        int a[]={2,4,6,8,10};
        subarray(a);
    }
}
