package DAY10;

import java.util.Arrays;

public class Test1 {
    public static void main(String[] args) {
        int[] arr = { 1, 3, 4, 6, 2, 9, 10 };

        int max = Arrays.stream(arr)
                .mapToObj(i -> Integer.valueOf(i))
                .max((a, b) -> a - b)
                .get();

        System.out.println(max);

        int min = Arrays.stream(arr)
                .mapToObj(i -> Integer.valueOf(i))
                .min((a, b) -> a - b)
                .get();

        System.out.println(min);

        int rd3 = Arrays.stream(arr)
                .mapToObj(i -> Integer.valueOf(i))
                .sorted((a, b) -> b - a)
                .skip(2)
                .limit(1)
                .findFirst()
                .get();

                

        System.out.println(rd3);

        int min1 = arr[0];
        int max1 = arr[0];

        int thirdMax = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < min1) {
                min1 = arr[i];
            }
            if (arr[i] > max1) {
                max1 = arr[i];
            }

        }


        Arrays.sort(arr);

        System.out.println(min1);
        System.out.println(max1);
        System.out.println(arr[arr.length-3]);

    }

}
