package DAY2;

import java.util.HashMap;
import java.util.Map;

public class _1_Two_sum {

    /*
     * Input: nums = [2,7,11,15], target = 9
     * Output: [0,1]
     * Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].
     */

    public static void main(String[] args) {

        int nums[] = { 11, 2, 15, 7 };
        int target = 9;

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int compliment = target - nums[i];
            if (map.containsKey(compliment)) {

                // return new int[]{map.get(compliment),i};

                System.out.println(map.get(compliment) + " " + i);

            }
            map.put(nums[i], i);

        }

    }

}
