import java.util.*;
public class sortingPractise {
    public static boolean sortingPractise(int arr1[] ,int arr2[], int key){
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        Collections.reverse(Arrays.asList(arr2));
        for (int i = 0; i < arr1.length; i++) {
            if ((arr1[i]+arr2[i] < key)){
                return false;
            }
            
        }
        return true;

    }
    public static void main(String[] args) {
        int arr1[] = {1,2,2,1};
        int arr2[] = { 3,3,3,4 };
        int key = 5;
        if (sortingPractise(arr1, arr2, key)) {
            System.out.println("yes");
        }else {
            System.out.println("no");
        }

    }
}
