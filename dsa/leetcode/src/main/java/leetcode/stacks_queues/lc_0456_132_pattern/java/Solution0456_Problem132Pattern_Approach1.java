package leetcode.stacks_queues.lc_0456_132_pattern.java;

// Problem: 132 Pattern
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/132-pattern/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #456 - 132 Pattern (Medium)
 *
 * Given an array of n integers nums, a 132 pattern is a subsequence of three integers nums[i], nums[j] and
 * nums[k] such that i < j < k and nums[i] < nums[k] < nums[j].
 *
 * Return true if there is a 132 pattern in nums, otherwise, return false.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4]
 * Output: false
 * Explanation: There is no 132 pattern in the sequence.
 *
 * Example 2:
 *
 * Input: nums = [3,1,4,2]
 * Output: true
 * Explanation: There is a 132 pattern in the sequence: [1, 4, 2].
 *
 * Example 3:
 *
 * Input: nums = [-1,3,2,0]
 * Output: true
 * Explanation: There are three 132 patterns in the sequence: [-1, 3, 2], [-1, 3, 0] and [-1, 2, 0].
 *
 * Constraints:
 *
 * - n == nums.length
 *
 * - 1 <= n <= 2 * 10^5
 *
 * - -10^9 <= nums[i] <= 10^9
 */
public class Solution0456_Problem132Pattern_Approach1 {
    public boolean find132pattern(int[] nums) {
        for (int i = 0; i < nums.length - 2; i++) {
            for (int j = i + 1; j < nums.length - 1; j++) {
                for (int k = j + 1; k < nums.length; k++) {
                    if (nums[k] > nums[i] && nums[j] > nums[k]) return true;
                }
            }
        }
        return false;
    }
}
