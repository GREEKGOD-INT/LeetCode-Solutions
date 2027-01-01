class Solution {
    public int gcdOfOddEvenSums(int n) {

        int sumOdd = n * n;
        int sumEven = n * (n + 1);

        return findGCD(sumOdd, sumEven);
    }

    public static int findGCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return Math.abs(a);
    }
}