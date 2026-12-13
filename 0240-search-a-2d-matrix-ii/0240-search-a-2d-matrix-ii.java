class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;
        for (int[] arr : matrix) {
            boolean ans = binarySearch(arr, target);
            if (ans) return true;
        }
        return false;
    }

    public boolean binarySearch(int[] arr, int target) {
        int n = arr.length;
        int lo = 0;
        int hi = arr.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (arr[mid] == target) {
                return true;
            } else if (arr[mid] > target) {
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }
        return false;
    }
}