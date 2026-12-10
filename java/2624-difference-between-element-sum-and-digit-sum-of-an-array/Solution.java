class Solution {
    public int differenceOfSum(int[] nums) {

        int esum = 0; 
        int dsum = 0;

        for(int i=0;i<nums.length;i++){
            
            esum +=nums[i];
            int num = nums[i];

            if(num<=9){
                dsum += num;
            }

            else{
                while(num>0){
                int digit = num%10;
                dsum += digit ; 
                num = num/10;
                }
            }

        }
        return Math.abs(esum - dsum);
    }
}