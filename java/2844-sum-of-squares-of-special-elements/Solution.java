class Solution {
    public int sumOfSquares(int[] nums) {
        int n = nums.length ;
        int sSum=0;
        for(int i=0;i<n;i++){
            if(n%(i+1)==0){
                sSum+=(nums[i]*nums[i]);
            }
        }
        return sSum;
    }
}