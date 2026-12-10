class Solution {
    public int romanToInt(String s) {
        int l = s.length();
        int val = 0;

        for (int i = 0; i < l; i++) {

            if (s.charAt(i) == 'I') {

                if (i + 1 < l && (s.charAt(i + 1) == 'V' || s.charAt(i + 1) == 'X'))
                    val -= 1;

                else
                    val += 1;
            }

            else if (s.charAt(i) == 'V')
                val += 5;

            else if (s.charAt(i) == 'X') {
                if (i + 1 < l && (s.charAt(i + 1) == 'L' || s.charAt(i + 1) == 'C'))
                    val -= 10;
                else
                    val += 10;
            }

            else if (s.charAt(i) == 'L')
                val += 50;

            else if (s.charAt(i) == 'C') {
                if (i + 1 < l && (s.charAt(i + 1) == 'D' || s.charAt(i + 1) == 'M'))
                    val -= 100;
                else
                    val += 100;
            }

            else if (s.charAt(i) == 'D')
                val += 500;
            else if (s.charAt(i) == 'M')
                val += 1000;
                
        }
        return val;
    }
}