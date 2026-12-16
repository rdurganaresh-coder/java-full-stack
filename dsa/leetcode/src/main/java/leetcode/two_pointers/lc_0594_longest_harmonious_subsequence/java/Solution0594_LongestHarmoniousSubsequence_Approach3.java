package leetcode.two_pointers.lc_0594_longest_harmonious_subsequence.java;

// Problem: Longest Harmonious Subsequence
// Approach 3/3: CPP / JAVA / PYTHON ||🫅Counting ||🫅Map ||😊Easy to understand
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
public class Solution0594_LongestHarmoniousSubsequence_Approach3 {
    public int findLHS(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        int maxLen = 0;
        for (int key : map.keySet()) {
            if (map.containsKey(key + 1)) {
                maxLen = Math.max(maxLen, map.get(key) + map.get(key + 1));
            }
        }
        return maxLen;
    }
}
