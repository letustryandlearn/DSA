package DAY3;

public class _238_productof_elements_exceptself {
    public static void main(String[] args) {

        // Input: nums = [1,2,3,4]

        int[] nums = { 1, 2, 3, 4 };

        int[] left = new int[nums.length];
        int[] right = new int[nums.length];

        left[0] = 1;

        for (int i = 1; i < nums.length; i++) {

            left[i] = left[i - 1] * nums[i - 1];
        }

        right[nums.length - 1] = 1;
        for (int i = nums.length - 2; i <= 0; i--) {

            right[i] = right[i + 1] * nums[i + 1];
        }

        for (int i = 0; i < nums.length; i++) {

            nums[i] = left[i] * right[i];

        }
        
        

    }

}
