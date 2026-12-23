class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        int jumps = 0;
        int l = 0;
        int r = 0;
        while (r < n - 1) {
            int f = 0;
            for (int i = l; i <= r; i++) {
                f = Math.max(i + nums[i], f);
            }
            l = r + 1;
            r = f;
            jumps++;
        }
        return jumps;
    }
}