public class mergeSortEg {
    public static void printArr(String arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void mergeSort(String arr[], int si, int ei){
        if (si>=ei){
            return;
        }
        //kaam
        int mid = si + (ei - si)/2;  // or (si+ei)/2
        mergeSort(arr, si, mid); //left part
        mergeSort(arr, mid+1, ei); //right part

        merge(arr, si, mid, ei);
    }

    public static void merge(String arr[], int si, int mid, int ei) {
        //no of elements in temp->left(0,3)=4 & right(4,6)=3 -> 6-0+1
        String temp[] = new String[ei-si+1];
        int i = si;  //iterator for left part
        int j = mid+1; //iterator for right part
        int k = 0;  //iterator for temp arr

        while (i<=mid && j<=ei) {
            if (arr[i].compareTo(arr[j]) < 0) {
                temp[k] = arr[i];
                i++;
            }
            // else if (arr[i].charAt(0) == arr[j].charAt(0)) {
            //     if (arr[i].charAt(1) < arr[j].charAt(1)) {
            //         temp[k] = arr[i];
            //         i++;
            //     }
            // }
            else {
                temp[k] = arr[j];
                j++;
            }
            k++; 
        }
        //left part
        while (i <= mid) {
            temp[k++] = arr[i++];
            
        }

        //right part
        while (j <= ei) {
            temp[k++] = arr[j++];
            
        }
        
        //copy to orginal arr
        for (k=0, i=si; k<temp.length; k++, i++) {
            arr[i] = temp[k];
            
        }
    }

    public static void main(String[] args) {
        String arr[] = {"sun", "earth", "mars", "mercury"};
        mergeSort(arr, 0, arr.length-1);
        printArr(arr);
    }
}

/* time complexity = o (n logn)
   space complexity = o (n)
   depth first Sort
*/
