class Solution {
    public int[] searchRange(int[] nums, int target) {
        int []result = {-1,-1};
        int left = binarySearch(nums,target,true);
        int right = binarySearch(nums, target,false);
        result[0]=left;
        result[1]=right;
        return result;
    }

    private int binarySearch(int nums[] , int target , boolean isSearchingLeft){
        int lb =0;
        int ub =nums.length -1;
        int index = -1;//we haven't find the right index 

        while(lb<=ub){
            int mid = (ub + lb)/2;

            if(nums[mid]>target)
                ub=mid-1;
            else if(nums[mid]<target)
                lb=mid+1;
            else{
                index=mid;
                if(isSearchingLeft)
                    ub=mid-1;
                else
                    lb=mid+1;
            } 
        }
        return index;
    }
}