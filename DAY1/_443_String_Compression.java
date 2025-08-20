package DAY1;
public class _443_String_Compression {

    public static void main(String[] args) {
        String str = "aaabbcdeebb";// a3b2cde2b2

        char[] chars = str.toCharArray();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < chars.length; i++) {
            int count = 1;
            while (i < chars.length - 1 && (chars[i] == chars[i + 1])) {
                count++;
                i++;
            }
            sb.append(chars[i]);
            if (count > 1) {
                sb.append(count);
            }
        }
        char[] result = sb.toString().toCharArray();
        System.arraycopy(result, 0, chars, 0, result.length);
    }
    /*
     * 
     * 
     * 
     * StringBuilder sb = new StringBuilder();
     * 
     * for (int i = 0; i < chars.length; i++) {
     * int count = 1;
     * while (i < chars.length - 1 && (chars[i] == chars[i + 1])) {
     * count++;
     * i++;
     * }
     * sb.append(chars[i]);
     * if (count > 1) {
     * sb.append(count);
     * }
     * }
     * 
     * char[] result = sb.toString().toCharArray();
     * System.arraycopy(result, 0, chars, 0, result.length);
     * 
     * return sb.toString().length();
     */

}
