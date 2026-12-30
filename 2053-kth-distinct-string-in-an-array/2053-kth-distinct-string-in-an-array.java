class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        Map<String, Integer> map = new LinkedHashMap<>();
        for (int i = 0; i < n; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        map.entrySet().removeIf(entry -> entry.getValue() > 1);

        if (k > map.size()) return "";

        int i = 1;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (i == k) {
                return entry.getKey();
            }
            i++;
        }

        return "";
    }
}