public class MinMaxInArray {
    public static int min(int a[]){
        int temp=Integer.MAX_VALUE;
        for (int i = 0; i < a.length; i++) {
            temp = Math.min(temp, a[i]);
        }
        return temp;
    }
    
    public static int max(int a[]){
        int temp=Integer.MIN_VALUE;
        for (int i = 0; i < a.length; i++) {
            temp = Math.max(temp, a[i]);
        }
        return temp;
    }

    public static void main(String[] args) {
        int a[]={4,2,1,8,6,79,85};
        System.out.println(min(a));
        System.out.println(max(a));
    }
}
