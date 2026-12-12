class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        Map<Integer, Integer> map = new TreeMap<>();
        for (int i = 0; i < n; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        int i = 0;
        for (Map.Entry<Integer, Integer> entry: map.entrySet()){
            if (entry.getValue() > 1){
                Arrays.fill(nums, i, i+2, entry.getKey());
                i+=2;
            } else {
                Arrays.fill(nums, i, i+1, entry.getKey());
                i++;
            }
        }
        return i;
    }
}