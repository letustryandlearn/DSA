package DAY3;

public class _287_findDuplicates {

    public static void main(String[] args) {
        // 1,3,4,2,2

        int[] nums = { 2, 6, 6, 1, 3, 5, 7, 4 };

        int slow = 0;
        int fast = 0;
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        System.out.println(slow);
        System.out.println(fast);




        fast = 0;
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];

        }

        System.out.println(slow);
        System.out.println(fast);

    }

}
