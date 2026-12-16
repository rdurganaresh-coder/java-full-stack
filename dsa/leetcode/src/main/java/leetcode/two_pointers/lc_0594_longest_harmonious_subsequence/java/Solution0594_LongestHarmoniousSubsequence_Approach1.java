package leetcode.two_pointers.lc_0594_longest_harmonious_subsequence.java;

// Problem: Longest Harmonious Subsequence
// Approach 1/3: Easy Solution with Intuition🔥🔥|| 2 Approaches🚀
// Source: https://leetcode.com/problems/longest-harmonious-subsequence/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #594 - Longest Harmonious Subsequence (Easy)
 *
 * We define a harmonious array as an array where the difference between its maximum value and its minimum
 * value is exactly 1.
 *
 * Given an integer array nums, return the length of its longest harmonious subsequence among all its
 * possible subsequences.
 *
 * Example 1:
 *
 * Input: nums = [1,3,2,2,5,2,3,7]
 *
 * Output: 5
 *
 * Explanation:
 *
 * The longest harmonious subsequence is [3,2,2,2,3].
 *
 * Example 2:
 *
 * Input: nums = [1,2,3,4]
 *
 * Output: 2
 *
 * Explanation:
 *
 * The longest harmonious subsequences are [1,2], [2,3], and [3,4], all of which have a length of 2.
 *
 * Example 3:
 *
 * Input: nums = [1,1,1,1]
 *
 * Output: 0
 *
 * Explanation:
 *
 * No harmonic subsequence exists.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 2 * 10^4
 *
 * - -10^9 <= nums[i] <= 10^9
 */
public class Solution0594_LongestHarmoniousSubsequence_Approach1 {
    public int findLHS(int[] nums) {
        Arrays.sort(nums);
        int l = 0, r = 1, res = 0;
        while(r < nums.length) {
            int diff = nums[r] - nums[l];
            if(diff == 1) res = Math.max(res, r - l + 1);
            if(diff <= 1) r++;
            else l++;
        }

        return res;
    }
}
