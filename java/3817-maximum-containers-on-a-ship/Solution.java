class Solution {
    public int maxContainers(int n, int w, int maxWeight) {
        int totalcont=n*n;
        int Maxpossible = maxWeight/w;
        return Math.min(totalcont , Maxpossible);
    }
}