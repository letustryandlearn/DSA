package DAY3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class _56_merge_intervals {

    public static void main(String[] args) {
        // Input: intervals = [[1,3],[2,6],[8,10],[15,18]]

        int[][] intervals = { { 1, 3 }, { 2, 6 }, { 8, 10 }, { 15, 18 } };

        Arrays.sort(intervals, Comparator.comparingInt(arr -> arr[0]));

        List<int[]> result = new ArrayList<>();

        int[] currentInterval = intervals[0];

        result.add(currentInterval);

        for (int[] interval : intervals) {

            if (interval[0] <= currentInterval[1]) {

                currentInterval[1] = Math.max(interval[1], currentInterval[1]);

            } else {
                currentInterval = interval;
                result.add(currentInterval);
            }

        }

        System.out.println(result);
        System.out.println(result.toArray(new int[result.size()][]));

    }

}
