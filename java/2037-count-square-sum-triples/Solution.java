class Solution {
    public int countTriples(int n) {
        int counter=0;
        for(int a=1;a<n;a++){
            for(int b=a+1;b<n;b++){
                int sqSum=(a*a)+(b*b);
                int c = (int)Math.sqrt(sqSum);

                if(c*c==sqSum && c<=n){
                    counter+=2;
                }
            }
        }
        return counter;
    }
}