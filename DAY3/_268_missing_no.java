package DAY3;

public class _268_missing_no {
    public static void main(String[] args) {

        int[] nums = { 1, 2, 3, 5, 6,7,8,9,10 };

        int xor = 0;

        for (int i = 0; i <= nums.length; i++) {

            xor = xor ^ i;
            System.out.println(xor);
        }

        for (int i = 0; i < nums.length; i++) {

        xor = xor ^ nums[i];
        }

      //  System.out.println(xor);
        //return xor;
        
    }
    
}
