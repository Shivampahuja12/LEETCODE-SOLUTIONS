class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int first = -1;
        for (int i = n - 1; i > 0; i--) {
            if (nums[i] > nums[i - 1]) {
                first = i - 1;
                break;
            }
        }

        if (first != -1) {

            int end = first;
            for (int i = n - 1; i > first; i--) {
                if (nums[i] > nums[first]) {
                    end = i;
                    break;
                }
            }

            int temp = nums[first];
            nums[first] = nums[end];
            nums[end] = temp;
        }
        
        reverse(nums, first + 1, n - 1);
    }

    public void reverse(int[] arr, int i, int j) {
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++;
            j--;
        }
    }
}