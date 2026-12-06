class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        for (char ch : s.toCharArray()) {
            int n = sb.length();
            if (n > 0) {
                char top = sb.charAt(n - 1);
                if (Math.abs(ch - top) == 1 ||
                    Math.abs(ch - top) == 25) {
                    sb.deleteCharAt(n - 1);
                    continue;
                }
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}