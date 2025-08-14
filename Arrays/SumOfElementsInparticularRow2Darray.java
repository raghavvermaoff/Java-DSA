public class SumOfElementsInparticularRow2Darray {
    public static int sum(int arr[][]){
        int sum=0;
        for (int col = 0; col < arr[0].length; col++){
            sum+=arr[1][col];
        }
        return sum;

    }
    
    public static void main(String[] args) {
        int arr[][] =  { {1,4,9},{4,8,5},{2,2,3} };
        System.out.println(sum(arr));
    }
}
