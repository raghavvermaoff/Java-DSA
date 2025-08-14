// public class inversionCount {
//     public static int inversion(int arr[]){
//         int count = 0;
//         for (int i = 0; i < arr.length; i++) {
//             for (int j = 0; j < arr.length; j++) {
//                 if (i<j && arr[i]>arr[j]) {
//                     count++;
//                 }
//             }
//         }
//         return count;
//     }
//     public static void main(String[] args) {
//         int arr[] = {5,5,5};
//         System.out.print(inversion(arr));
//     }
// }

public class inversionCount {

    public static int mergeSort(int[] arr, int[] temp, int left, int right) {
        int mid, invCount = 0;

        if (left < right) {
            mid = (left + right) / 2;

            invCount += mergeSort(arr, temp, left, mid);
            invCount += mergeSort(arr, temp, mid + 1, right);

            invCount += merge(arr, temp, left, mid + 1, right);
        }

        return invCount;
    }

    public static int merge(int[] arr, int[] temp, int left, int mid, int right) {
        int i = left;     // left subarray
        int j = mid;      // right subarray
        int k = left;     // merged array
        int invCount = 0;

        while (i <= mid - 1 && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];

                // Inversion will be (mid - i)
                invCount += (mid - i);
            }
        }

        // Copy remaining elements
        while (i <= mid - 1)
            temp[k++] = arr[i++];

        while (j <= right)
            temp[k++] = arr[j++];

        // Copy back to original array
        for (i = left; i <= right; i++)
            arr[i] = temp[i];

        return invCount;
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 1, 3, 5};
        int[] temp = new int[arr.length];
        int result = mergeSort(arr, temp, 0, arr.length - 1);
        System.out.println("Inversion Count = " + result);
    }
}
