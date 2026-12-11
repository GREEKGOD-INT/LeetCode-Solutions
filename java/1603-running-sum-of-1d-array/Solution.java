class Solution {
    public int[] runningSum(int[] nums) {
         int n = nums.length;
         int sum[]=new int[n];
         sum[0]=nums[0];

         for(int i=1 ; i<n ; i++){
            sum[i] = sum[i-1]+ nums[i];
         }
         return sum;

        /**
        

         int n = nums.length;
        int sum[] = new int[n];

        for(int i =0; i<n ; i++){
            sum[i] = 0;
            for (int j=0; j<=i ; j++){
                sum[i]+=nums[j];
            }
        }
         */

    }
    
}