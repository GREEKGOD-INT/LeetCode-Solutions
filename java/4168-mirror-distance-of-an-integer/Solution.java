class Solution {
    public int mirrorDistance(int n) {

        int num = n;
        int rev=0;

        while(num>0){
            int digit = num%10;
            rev = rev*10 + digit;
            num=num/10;
        }

        int diff = n-rev;
        if(diff<0)
            diff = (-1*diff);
        
        return diff;
    }
}