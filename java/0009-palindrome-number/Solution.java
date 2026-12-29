class Solution {
    public boolean isPalindrome(int x) {

        int p=0,y=x;

        if (x<0)
          return false ;
        
        else{
            while(y!=0) {
                int digit = y % 10;
                p = p * 10 + digit;
                y = y / 10;
            }
        }
        return (p==x);
    }
}