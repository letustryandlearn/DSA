package DAY2;

public class _53_max_subArray_sum {
    
    //Input: nums = [-2,1,-3,4,-1,2,1,-5,4]
   // Output: 6

  public static void main(String[] args) {
    
  int[]  nums = {-2,1,-3,4,1,1,2,1,-5,4};

       int maxSum = 0;
       int maxCurrSum = 0;



       for (int i = 0; i < nums.length; i++) {

           maxCurrSum = maxCurrSum + nums[i];

           maxCurrSum = Math.max(maxCurrSum, nums[i]);

           maxSum = Math.max(maxSum, maxCurrSum);

       }
       
       System.out.println(maxSum);
        



        
    }
    
}
