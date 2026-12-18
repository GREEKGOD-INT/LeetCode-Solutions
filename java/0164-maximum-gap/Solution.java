import java.util.Arrays;
class Solution {
    public int maximumGap(int[] nums) {
        Arrays.sort(nums);
        int diff=0;
        for(int i=0;i<nums.length-1;i++){
            int nextdiff=nums[i+1]-nums[i];
            diff = (diff>nextdiff)? diff:nextdiff;
        }
        return diff;

    }
}