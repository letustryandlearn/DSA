package DAY1;

public class _647_palindromic_substrings {
    public static void main(String[] args) {
        String str = "abbac";

        int count = 0;

        for (int i = 0; i < str.length(); i++) {

            // odd-length palindromes
            int low = i, high = i;
            while (low >= 0 && high < str.length() && str.charAt(low) == str.charAt(high)) {
                System.out.println(str.substring(low, high + 1));
                count++;
                low--;
                high++;
            }

            // even-length palindromes
            low = i;
            high = i + 1;
            while (low >= 0 && high < str.length() && str.charAt(low) == str.charAt(high)) {
                System.out.println(str.substring(low, high + 1));
                count++;
                low--;
                high++;
            }
        }
        System.out.println("Total palindromic substrings: " + count);
    }

}
