class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        // left[i]: length of the longest non-decreasing subarray ending at i
        int[] left = new int[n];
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = (nums[i] >= nums[i - 1]) ? left[i - 1] + 1 : 1;
        }

        // right[i]: length of the longest non-decreasing subarray starting at i
        int[] right = new int[n];
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = (nums[i] <= nums[i + 1]) ? right[i + 1] + 1 : 1;
        }

        // Replacing either end of the array
        int maxLen = Math.max(right[1] + 1, left[n - 2] + 1);

        // Try replacing each middle element nums[i]
        for (int i = 1; i < n - 1; i++) {
            if (nums[i - 1] <= nums[i + 1]) {
                // Can bridge the left and right subarrays
                maxLen = Math.max(maxLen, left[i - 1] + 1 + right[i + 1]);
            } else {
                // Can only extend either the left or right subarray by 1
                maxLen = Math.max(maxLen, Math.max(left[i - 1] + 1, right[i + 1] + 1));
            }
        }

        return maxLen;
    }
}
