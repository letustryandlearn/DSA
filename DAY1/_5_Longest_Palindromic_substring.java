package DAY1;

public class _5_Longest_Palindromic_substring {

    public static void main(String[] args) {

        String str = "abbac";

        String maxPalindrom = "";

        for (int i = 0; i < str.length(); i++) {

            // odd-length palindromes
            int low = i, high = i;
            while (low >= 0 && high < str.length() && str.charAt(low) == str.charAt(high)) {
               
                String curPal=str.substring(low, high + 1);
                if (curPal.length() > maxPalindrom.length()) {
                    maxPalindrom = curPal;
                }
                low--;
                high++;
            }

            // even-length palindromes
            low = i;
            high = i + 1;
            while (low >= 0 && high < str.length() && str.charAt(low) == str.charAt(high)) {
                String curPal = str.substring(low, high + 1);
                if (curPal.length() > maxPalindrom.length()) {
                    maxPalindrom = curPal;
                }
                low--;
                high++;
            }
        }
        System.out.println(maxPalindrom);

    }

}
