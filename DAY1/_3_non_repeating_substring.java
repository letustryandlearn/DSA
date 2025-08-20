package DAY1;

import java.util.HashSet;

public class _3_non_repeating_substring {

    public static void main(String[] args) {

        String str = "abbccdeff";

        int maxCount = 0;
        int left = 0;
        int right = 0;

        HashSet<Character> chSet = new HashSet<>();

        for (int i = 0; i < str.length(); i++) {
            right = i;
            while (chSet.contains(str.charAt(right))) {
                chSet.remove(str.charAt(left));
                left++;

            }

            chSet.add(str.charAt(right));
            maxCount = Math.max(maxCount, right - left + 1);
        }

        System.out.println(maxCount);
        System.out.println(chSet);

    }

}
