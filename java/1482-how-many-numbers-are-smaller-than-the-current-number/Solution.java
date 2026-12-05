class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        
        int n=nums.length;int count;
        int result[]=new int[n];

        for(int i=0; i<n ; i++){
            count=0;
            for(int j=0; j<n ; j++){
                if(nums[j]<nums[i])
                    count++;
            }
            result[i]=count;
        }
        return result;
    }
}