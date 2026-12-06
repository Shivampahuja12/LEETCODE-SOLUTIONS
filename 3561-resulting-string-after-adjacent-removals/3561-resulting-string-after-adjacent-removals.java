class Solution {
    public String resultingString(String s) {
        int n = s.length();
        Stack<Character> st = new Stack<>();
        st.push(s.charAt(0));
        for (int i = 1; i < n; i++) {
            char ch = s.charAt(i);
            if (!st.isEmpty() && (Math.abs(ch - st.peek()) == 1 || (st.peek() == 'z' && ch == 'a') || (st.peek() == 'a' && ch == 'z'))) {
                st.pop();
            } else {
                st.push(ch);
            }
        }
        StringBuilder sb = new StringBuilder();
        int size = st.size();
        for (int i = 0; i < size; i++) {
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}