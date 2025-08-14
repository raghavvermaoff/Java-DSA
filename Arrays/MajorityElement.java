public class MajorityElement {
    public static int majority(int arr[]){
        int majority_count = arr.length/2;
        for (int i = 0; i < arr.length; i++) {
            int count = 0;
            for (int j = 0; j < arr.length; j++) {
                if (arr[i]==arr[j]) {
                    count++;
                    
                }
                if (count > majority_count) {
                    return arr[i];
                }
                
            }
            
        }
        return -1;
    }

    public static void main(String[] args) {
        int arr[] = {10,9,9,9,10};
        int n = arr.length;
        System.out.print(majority(arr));
    }
}
