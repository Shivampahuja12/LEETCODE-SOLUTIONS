class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        int pref[] = new int[n];
        int suff[] = new int[n];
        int sum1 = 0;
        int sum2 = 0;
        for (int i=0; i<n; i++){
            sum1 += nums[i];
            sum2 += nums[n-i-1];
            pref[i] = sum1;
            suff[n-i-1] = sum2;
        }
        for (int i = 0; i < suff.length; i++) {
            if (suff[i] == pref[i]) {
                return i;
            }
        }
        return -1;
    }
}