package DAY3;

public class _42_MAX_water_Trap {

    public static void main(String[] args) {
        // height = [1,8,6,2,5,4,8,3,7]

        int[] heights = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };

        int left = 0;
        int right = heights.length - 1;

        int maxLeft = 0;
        int maxRight = 0;
        int water = 0;

        while (left < right) {

            if (heights[left] < heights[right]) {

                if (heights[left] > maxLeft) {
                    maxLeft = heights[left];
                } else {
                    water = water + maxLeft - heights[left];
                }

                left++;

            } else {

                if (heights[right] > maxRight) {
                    maxRight = heights[right];
                } else {
                    water = water + maxRight - heights[right];
                }
                right--;
            }

        }

        System.out.println(water);

    }

}
