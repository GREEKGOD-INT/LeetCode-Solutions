class Solution {
    public int integerBreak(int n) {

        int product = 1;

        if(n == 2) {
            return 1;
        }
        else if(n == 3) {
            return 2;
        }
        else {
            while(n > 4) {
                product *= 3;
                n -= 3;
            }

            product *= n;
            return product;
        }
    }
}