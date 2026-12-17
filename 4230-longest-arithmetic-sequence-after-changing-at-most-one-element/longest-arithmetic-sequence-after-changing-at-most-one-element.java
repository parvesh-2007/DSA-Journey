
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Longest arithmetic subarray ending at i
        for (int i = 0; i < n; i++) {
            left[i] = 2;

            if (i >= 2 &&
                nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Longest arithmetic subarray starting at i
        for (int i = n - 1; i >= 0; i--) {
            right[i] = 2;

            if (i + 2 < n &&
                nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        // Modify first or last element
        int ans = Math.max(left[n - 2], right[1]) + 1;

        // Try modifying every middle element
        for (int i = 1; i < n - 1; i++) {

            // Extend only left or only right
            int curr = Math.max(left[i - 1], right[i + 1]) + 1;

            long diff = (long) nums[i + 1] - nums[i - 1];

            // Join both sides if middle value is an integer
            if (diff % 2 == 0) {

                diff /= 2;

                int l = 1;
                int r = 1;

                if (i > 1 &&
                    (long) nums[i - 1] - nums[i - 2] == diff) {
                    l = left[i - 1];
                }

                if (i + 2 < n &&
                    (long) nums[i + 2] - nums[i + 1] == diff) {
                    r = right[i + 1];
                }

                curr = Math.max(curr, l + r + 1);
            }

            ans = Math.max(ans, curr);
        }

        return ans;
    }
}
