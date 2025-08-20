package day4;

import java.util.HashMap;
import java.util.Map;

public class _560_sbiarry_sum_wqual_k {

    public static void main(String[] args) {
        int[] nums = { 1, 2, 3 };
        int k = 3;
        int count = 0, sum = 0;
        Map<Integer, Integer> prefixSumCount = new HashMap<>();

        prefixSumCount.put(0, 1); // For subarrays that start from index 0

        for (int num : nums) {
            sum += num;
            System.out.println("sum : " + sum);

            if (prefixSumCount.containsKey(sum - k)) {
                count += prefixSumCount.get(sum - k);
                System.out.println("count : " + count);
            }

            prefixSumCount.put(sum, prefixSumCount.getOrDefault(sum, 0) + 1);
            System.out.println("prefixSumCount : " +prefixSumCount.toString());

            System.out.println(" ");
            System.out.println("-------------------------------");
            System.out.println(" ");
        }

        System.out.println(count);
    }

}
