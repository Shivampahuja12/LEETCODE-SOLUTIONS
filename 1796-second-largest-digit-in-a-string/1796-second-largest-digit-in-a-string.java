class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int max = Integer.MIN_VALUE;
        int smax = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            int digit = ch - '0';
            if (Character.isDigit(ch)) {
                if (digit > max) {
                    smax = max;
                    max = digit;
                } else if (digit > smax && digit < max) {
                    smax = Math.max(smax, digit);
                }
            }
        }
        if (smax == Integer.MIN_VALUE) return -1;
        else return smax;
    }
}