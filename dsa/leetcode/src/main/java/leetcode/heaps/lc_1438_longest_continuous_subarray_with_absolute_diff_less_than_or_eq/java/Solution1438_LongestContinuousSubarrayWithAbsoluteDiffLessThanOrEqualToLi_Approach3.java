package leetcode.heaps.lc_1438_longest_continuous_subarray_with_absolute_diff_less_than_or_eq.java;

// Problem: Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/longest-continuous-subarray-with-absolute-diff-less-than-or-equal-to-limit/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1438 - Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit (Medium)
 *
 * You are given an array of integers nums and an integer limit.
 *
 * Return the size of the longest non-empty subarray such that the absolute difference between every pair of
 * elements in this subarray is less than or equal to limit.
 *
 * Example 1:
 *
 * Input: nums = [8,2,4,7], limit = 4
 *
 * Output: 2
 *
 * Explanation:
 *
 * Checking every subarray, where the absolute difference is taken over all pairs of its elements:
 *
 * [8] with maximum absolute diff |8-8| = 0 <= 4.
 *
 * [8,2] with maximum absolute diff |8-2| = 6 > 4.
 *
 * [8,2,4] with maximum absolute diff |8-2| = 6 > 4.
 *
 * [8,2,4,7] with maximum absolute diff |8-2| = 6 > 4.
 *
 * [2] with maximum absolute diff |2-2| = 0 <= 4.
 *
 * [2,4] with maximum absolute diff |4-2| = 2 <= 4.
 *
 * [2,4,7] with maximum absolute diff |7-2| = 5 > 4. Note that the pair (2, 7) is not adjacent, but it is
 * still compared.
 *
 * [4] with maximum absolute diff |4-4| = 0 <= 4.
 *
 * [4,7] with maximum absolute diff |7-4| = 3 <= 4.
 *
 * [7] with maximum absolute diff |7-7| = 0 <= 4.
 *
 * Therefore, the size of the longest subarray is 2.
 *
 * Example 2:
 *
 * Input: nums = [10,1,2,4,7,2], limit = 5
 *
 * Output: 4
 *
 * Explanation:
 *
 * The subarray [2,4,7,2] is valid because every pair of its elements differs by at most 5, the largest
 * being |7-2| = 5.
 *
 * It cannot be extended to the left, since [1,2,4,7,2] contains the pair (1, 7) with |7-1| = 6 > 5.
 * Therefore, the size of the longest subarray is 4.
 *
 * Example 3:
 *
 * Input: nums = [4,2,2,2,4,4,2,2], limit = 0
 *
 * Output: 3
 *
 * Explanation:
 *
 * Since limit = 0, every pair of elements in the subarray must be equal, so only runs of identical values
 * qualify.
 *
 * The longest such run is [2,2,2], of size 3.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^9
 *
 * - 0 <= limit <= 10^9
 */
public class Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach3 {

    public int longestSubarray(int[] nums, int limit) {
        Deque<Integer> maxDeque = new LinkedList<>();
        Deque<Integer> minDeque = new LinkedList<>();
        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < nums.length; ++right) {
            // Maintain the maxDeque in decreasing order
            while (!maxDeque.isEmpty() && maxDeque.peekLast() < nums[right]) {
                maxDeque.pollLast();
            }
            maxDeque.offerLast(nums[right]);

            // Maintain the minDeque in increasing order
            while (!minDeque.isEmpty() && minDeque.peekLast() > nums[right]) {
                minDeque.pollLast();
            }
            minDeque.offerLast(nums[right]);

            // Check if the current window exceeds the limit
            while (maxDeque.peekFirst() - minDeque.peekFirst() > limit) {
                // Remove the elements that are out of the current window
                if (maxDeque.peekFirst() == nums[left]) {
                    maxDeque.pollFirst();
                }
                if (minDeque.peekFirst() == nums[left]) {
                    minDeque.pollFirst();
                }
                ++left;
            }

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}
