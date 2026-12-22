class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> map = new TreeMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        List<Map.Entry<Character, Integer>> list = new ArrayList<>(map.entrySet());
        list.sort((a, b) -> b.getValue().compareTo(a.getValue()));
        while (k-- > 0 && !list.isEmpty()) {
            list.remove(0);
        }
        if (list.isEmpty()) {
            return 0;
        } else {
            int c = 0;
            for (Map.Entry<Character, Integer> entry : list) {
                c += entry.getValue();
            }
            return c;
        }
    }
}