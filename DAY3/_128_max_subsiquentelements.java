package DAY3;

import java.util.HashMap;
import java.util.Map;

public class _128_max_subsiquentelements {

    public static void main(String[] args) {

        // Input: nums = [100,4,200,1,3,2,5,6,]

        int nums[] = { 100, 4, 200, 1, 3, 2, 5, 6, 7, 8, 11, 12, 13, 14, 15, 16, 17 };
        Map<Integer, Boolean> elementsMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            elementsMap.put(nums[i], false);
        }
        int maxLength = 1;

        for (int num : nums) {
            int currentLength = 1;

            int nextNum = num + 1;

            while (elementsMap.containsKey(nextNum) && elementsMap.get(nextNum) == false) {
                currentLength++;
                elementsMap.put(nextNum, true);
                nextNum++;
            }

            int prevNum = num - 1;
            while (elementsMap.containsKey(prevNum) && elementsMap.get(prevNum) == false) {
                currentLength++;
                elementsMap.put(prevNum, true);
                prevNum--;
            }
            maxLength = Math.max(maxLength, currentLength);

        }

        System.out.println(maxLength);

    }

}
