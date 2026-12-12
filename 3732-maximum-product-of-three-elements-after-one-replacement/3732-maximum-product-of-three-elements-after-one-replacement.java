class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        long max1 = 0;
        long max2 = 0;
        for (int i = 0; i < n; i++) {
            int val = Math.abs(nums[i]);
            if (val > max1) {
                max2 = max1;
                max1 = val;
            } else if (val > max2) {
                max2 = val;
            }
        }
        return (100000L * max1 * max2);
    }
}