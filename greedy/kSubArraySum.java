public class kSubArraySum {
    public static boolean isValidSplit(int[] arr, int k, int maxSumAllowed) {
        int count = 1;
        int currSum = 0;

        for (int num : arr) {
            if (currSum + num > maxSumAllowed) {
                count++;
                currSum = num;
                if (count > k) return false;
            } else {
                currSum += num;
            }
        }
        return true;
    }

    public static int splitArray(int[] arr, int k) {
        int low = Integer.MIN_VALUE, high = 0;
        for (int num : arr) {
            low = Math.max(low, num);
            high += num;
        }

        int result = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (isValidSplit(arr, k, mid)) {
                result = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 1, 2};
        int[] arr2 = {1, 2, 3, 4};
        System.out.println("Output 1: " + splitArray(arr1, 2)); // 2
        System.out.println("Output 2: " + splitArray(arr2, 3)); // 4
    }
}

