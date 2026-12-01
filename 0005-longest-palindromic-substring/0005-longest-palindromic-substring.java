class Solution {
    public String longestPalindrome(String s) {
        String s1 = s;
        String s2 = new StringBuilder(s).reverse().toString();
        int n = s1.length();
        int m = s1.length();
        int endIdx = 0; // Track where the longest palindrome ends in s1
        int maxLen = 0;
        int[][] t = new int[n + 1][m + 1];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (n == 0 || m == 0) {
                    t[i][j] = 0;
                }
            }
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    t[i][j] = 1 + t[i - 1][j - 1];

                    // Ensure the matched substring is at the exact same position in s1 and reversed s2
                    if (t[i][j] > maxLen && (i - t[i][j] == n - j)) {
                        maxLen = t[i][j];
                        endIdx = i;
                    }
                } else {
                    t[i][j] = 0;
                }
            }
        }

        return s1.substring(endIdx - maxLen, endIdx);
    }
}