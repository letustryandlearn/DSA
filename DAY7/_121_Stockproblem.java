package DAY7;

public class _121_Stockproblem {

    public static void main(String[] args) {

        int[] nums = { 1, 2, 5, 11, 6, 4 ,10};

        int minPrice = nums[0];
        int maxProfit = 0;

        for (int i = 1; i < nums.length; i++) {

            minPrice = Math.min(minPrice, nums[i]);

            maxProfit = Math.max(maxProfit, nums[i] - minPrice);

        }
        
        System.out.println(maxProfit);




        
    }
    
}
