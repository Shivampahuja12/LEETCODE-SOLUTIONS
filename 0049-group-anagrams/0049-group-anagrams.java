import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // Map each sorted string (canonical key) to its list of original anagrams
        Map<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            // 1. Convert to char array and sort to get the canonical key
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String sortedStr = new String(chars);
            // 2. Add the original string to the corresponding group
            map.computeIfAbsent(sortedStr, k -> new ArrayList<>()).add(str);
        }
        // 3. Return all grouped lists
        return new ArrayList<>(map.values());
    }
}