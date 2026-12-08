class Solution {
    public boolean checkGoodInteger(int n) {
        int dsum = 0;
        int Ssum = 0;
        while(n>0){
            int digit = n%10 ;
            dsum += digit;
            Ssum += (digit * digit);
            n=n/10;
        }
        if(Ssum-dsum >= 50)
            return true;
        
        return false;
    }
}