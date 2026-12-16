
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Calculate longest non-decreasing subarray ending at i
        left[0] = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // Calculate longest non-decreasing subarray starting at i
        right[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        // Maximum without replacement
        int ans = 1;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);

            // Replace nums[i] and extend from the left
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            // Replace nums[i] and extend from the right
            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            // Replace nums[i] and join both sides
            if (i > 0 && i < n - 1 &&
                nums[i - 1] <= nums[i + 1]) {

                ans = Math.max(ans,
                    left[i - 1] + 1 + right[i + 1]);
            }
        }

        return Math.min(ans, n);
    }
}
