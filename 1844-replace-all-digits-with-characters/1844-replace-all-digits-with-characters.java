class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        int i = 1;
        while (i < n) {
            sb.append(shift("", s.charAt(i - 1), s.charAt(i)));
            i += 2;
        }
        sb.append(s.substring(i - 1));
        return sb.toString();
    }

    public String shift(String s, char c, char x) {
        return c + "" + (char) (c + (x - '0'));
    }
}