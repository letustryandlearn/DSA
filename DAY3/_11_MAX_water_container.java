package DAY3;

public class _11_MAX_water_container {

    public static void main(String[] args) {
        // height = [1,8,6,2,5,4,8,3,7]

        int[] heights = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };

        int left = 0;
        int right = heights.length - 1;

        int maxArea = 0;

        while (left < right) {

            int area = Math.min(heights[left], heights[right]) * (right - left);

            maxArea = Math.max(maxArea, area);
           
            if (heights[left] < heights[right]) {
                
                left++;
            }else{
                right--;
            }

        }

        System.out.println(maxArea);

    }

}
