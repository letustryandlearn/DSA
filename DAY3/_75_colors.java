package DAY3;

public class _75_colors {

    static void swap(int[] arr, int p1, int p2) {

        int temp = arr[p1];
        arr[p1] = arr[p2];
        arr[p2] = temp;

    }

    public static void main(String[] args) {
        int nums[] = { 2, 0, 2, 1,2, 1, 0 };

        int start = 0;
        int mid = 0;
        int end = nums.length - 1;

        while (mid <= end) {
            switch (nums[mid]) {
                case 0:
                    swap(nums, mid, start);
                    start++;
                    mid++;
                    break;
                case 1:
                    mid++;
                    break;

                case 2:
                    swap(nums, mid, end);
                    end--;
                    break;

            }

        }

        for (int a : nums) {
            System.out.println(a);
        }

    }

}
