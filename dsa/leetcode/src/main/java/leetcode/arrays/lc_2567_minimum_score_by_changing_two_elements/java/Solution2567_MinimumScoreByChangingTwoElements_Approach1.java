package leetcode.arrays.lc_2567_minimum_score_by_changing_two_elements.java;

// Problem: Minimum Score by Changing Two Elements
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/minimum-score-by-changing-two-elements/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2567 - Minimum Score by Changing Two Elements (Medium)
 *
 * You are given an integer array nums.
 *
 * - The low score of nums is the minimum absolute difference between elements at two different indices in nums.
 *
 * - The high score of nums is the maximum absolute difference between elements at two different indices in nums.
 *
 * - The score of nums is the sum of the high and low scores.
 *
 * Return the minimum score after changing two elements of nums.
 *
 * Example 1:
 *
 * Input: nums = [1,4,7,8,5]
 *
 * Output: 3
 *
 * Explanation:
 *
 * - Change nums[0] and nums[1] to be 6 so that nums becomes [6,6,7,8,5].
 *
 * - The low score is the minimum absolute difference: |6 - 6| = 0.
 *
 * - The high score is the maximum absolute difference: |8 - 5| = 3.
 *
 * - The sum of high and low score is 3.
 *
 * Example 2:
 *
 * Input: nums = [1,4,3]
 *
 * Output: 0
 *
 * Explanation:
 *
 * - Change nums[1] and nums[2] to 1 so that nums becomes [1,1,1].
 *
 * - The sum of maximum absolute difference and minimum absolute difference is 0.
 *
 * Constraints:
 *
 * - 3 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^9
 */
public class Solution2567_MinimumScoreByChangingTwoElements_Approach1 {

    public int minimizeSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        return Math.min(
            Math.min(nums[n - 3] - nums[0], nums[n - 2] - nums[1]),
            nums[n - 1] - nums[2]
        );
    }
}
