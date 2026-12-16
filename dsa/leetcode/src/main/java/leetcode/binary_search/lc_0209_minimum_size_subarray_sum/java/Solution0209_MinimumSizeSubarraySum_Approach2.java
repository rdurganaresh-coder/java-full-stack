package leetcode.binary_search.lc_0209_minimum_size_subarray_sum.java;

// Problem: Minimum Size Subarray Sum
// Approach 2/3: 【Video】Sliding Window Solution
// Source: https://leetcode.com/problems/minimum-size-subarray-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #209 - Minimum Size Subarray Sum (Medium)
 *
 * Given an array of positive integers nums and a positive integer target, return the minimal length of a
 * subarray whose sum is greater than or equal to target. If there is no such subarray, return 0 instead.
 *
 * Example 1:
 *
 * Input: target = 7, nums = [2,3,1,2,4,3]
 * Output: 2
 * Explanation: The subarray [4,3] has the minimal length under the problem constraint.
 *
 * Example 2:
 *
 * Input: target = 4, nums = [1,4,4]
 * Output: 1
 *
 * Example 3:
 *
 * Input: target = 11, nums = [1,1,1,1,1,1,1,1]
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= target <= 10^9
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^4
 *
 * Follow up: If you have figured out the O(n) solution, try coding another solution of which the time
 * complexity is O(n log(n)).
 */
public class Solution0209_MinimumSizeSubarraySum_Approach2 {
    public int minSubArrayLen(int target, int[] nums) {
        int minLen = Integer.MAX_VALUE;
        int left = 0;
        int curSum = 0;

        for (int right = 0; right < nums.length; right++) {
            curSum += nums[right];

            while (curSum >= target) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                }
                curSum -= nums[left];
                left++;
            }
        }
        
        return minLen != Integer.MAX_VALUE ? minLen : 0;        
    }
}
