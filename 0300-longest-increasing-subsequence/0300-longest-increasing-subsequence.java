class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[][] dp = new int[n][n + 1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return solve(0, -1, nums, dp);
    }

    private int solve(int idx, int prevIdx, int[] nums, int[][] dp) {
        if (idx == nums.length) {
            return 0;
        }

        if (dp[idx][prevIdx + 1] != -1) {
            return dp[idx][prevIdx + 1];
        }

        if (prevIdx == -1 || nums[idx] > nums[prevIdx]) {
            // We can either include nums[idx] or skip it
            dp[idx][prevIdx + 1] = Math.max(
                1 + solve(idx + 1, idx, nums, dp),
                solve(idx + 1, prevIdx, nums, dp)
            );
        } else {
            // Cannot include nums[idx], must skip it
            dp[idx][prevIdx + 1] = solve(idx + 1, prevIdx, nums, dp);
        }

        return dp[idx][prevIdx + 1];
    }
}