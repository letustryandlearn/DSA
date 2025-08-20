package DAY1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class _49_group_anagrams {

    static String getFrequency(String str) {
        int[] frequency = new int[26];
        for (char ch : str.toCharArray()) {
            frequency[ch - 'a']++;
        }
        char c = 'a';
        StringBuilder sb = new StringBuilder();
        for (int i : frequency) {
            sb.append(c);
            sb.append(i);
            c++;// a to b and like wise
        }
        return sb.toString();
    }

    public List<List<String>> groupAnagramsCategorizeBySorting(String[] strs) {

        if (strs == null || strs.length == 0)
            return new ArrayList<>();

        Map<String, List<String>> stringAnagramsMap = new HashMap<>();
        for (String s : strs) {

            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            String key = String.valueOf(arr);

            if (!stringAnagramsMap.containsKey(key)) {
                stringAnagramsMap.put(key, new ArrayList<>());
            } else {
                stringAnagramsMap.get(key).add(s);
            }

        }

        List<List<String>> resultList = new ArrayList<>();
        for (Map.Entry<String, List<String>> stringAnagrams : stringAnagramsMap.entrySet()) {
            resultList.add(stringAnagrams.getValue());
        }
        return resultList;
    }

    public static void main(String[] args) {

        String str[] = { "listen", "silent", "dog", "god", "cat" };

        Map<String, List<String>> map = new HashMap<>();

        for (String s : str) {

            String freqStr = getFrequency(s);
            if (map.containsKey(freqStr)) {

                map.get(freqStr).add(s);

            } else {
                ArrayList<String> list = new ArrayList<>();
                list.add(s);
                map.put(freqStr, list);
            }

        }

        System.out.println(map.values());

    }

}
