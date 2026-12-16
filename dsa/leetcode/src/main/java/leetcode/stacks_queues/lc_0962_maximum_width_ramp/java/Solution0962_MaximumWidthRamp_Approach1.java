package leetcode.stacks_queues.lc_0962_maximum_width_ramp.java;

// Problem: Maximum Width Ramp
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/maximum-width-ramp/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #962 - Maximum Width Ramp (Medium)
 *
 * A ramp in an integer array nums is a pair (i, j) for which i < j and nums[i] <= nums[j]. The width of
 * such a ramp is j - i.
 *
 * Given an integer array nums, return the maximum width of a ramp in nums. If there is no ramp in nums,
 * return 0.
 *
 * Example 1:
 *
 * Input: nums = [6,0,8,2,1,5]
 * Output: 4
 * Explanation: The maximum width ramp is achieved at (i, j) = (1, 5): nums[1] = 0 and nums[5] = 5.
 *
 * Example 2:
 *
 * Input: nums = [9,8,1,0,1,9,4,0,4,1]
 * Output: 7
 * Explanation: The maximum width ramp is achieved at (i, j) = (2, 9): nums[2] = 1 and nums[9] = 1.
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 5 * 10^4
 *
 * - 0 <= nums[i] <= 5 * 10^4
 */
public class Solution0962_MaximumWidthRamp_Approach1 {

    public int maxWidthRamp(int[] nums) {
        int n = nums.length;
        int maxWidth = 0;
        for (int i = 0; i < n; ++i) {
            for (int j = i + 1; j < n; ++j) {
                if (nums[i] <= nums[j]) {
                    maxWidth = Math.max(maxWidth, j - i);
                }
            }
        }
        return maxWidth;
    }
}
