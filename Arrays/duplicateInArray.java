import java.util.Arrays;
public class duplicateInArray {
    public static boolean containsDuplicate(int[] nums) {
        Arrays.sort(nums);
        for (int i=0; i<nums.length-1;i++){
            if (nums[i]==nums[i+1]) {
                return true;
            }

        }return false;
    }

    public static void main(String[] args) {
        int nums[] = {2,14,18,22,22};
        System.out.println(containsDuplicate(nums));
    }
}
