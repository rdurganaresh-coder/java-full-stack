package leetcode.two_pointers.lc_3097_shortest_subarray_with_or_at_least_k_ii.java;

// Problem: Shortest Subarray With OR at Least K II
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/shortest-subarray-with-or-at-least-k-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3097 - Shortest Subarray With OR at Least K II (Medium)
 *
 * You are given an array nums of non-negative integers and an integer k.
 *
 * An array is called special if the bitwise OR of all of its elements is at least k.
 *
 * Return the length of the shortest special non-empty subarray of nums, or return -1 if no special subarray
 * exists.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3], k = 2
 *
 * Output: 1
 *
 * Explanation:
 *
 * The subarray [3] has OR value of 3. Hence, we return 1.
 *
 * Example 2:
 *
 * Input: nums = [2,1,8], k = 10
 *
 * Output: 3
 *
 * Explanation:
 *
 * The subarray [2,1,8] has OR value of 11. Hence, we return 3.
 *
 * Example 3:
 *
 * Input: nums = [1,2], k = 0
 *
 * Output: 1
 *
 * Explanation:
 *
 * The subarray [1] has OR value of 1. Hence, we return 1.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 2 * 10^5
 *
 * - 0 <= nums[i] <= 10^9
 *
 * - 0 <= k <= 10^9
 */
public class Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach1 {

    public int minimumSubarrayLength(int[] nums, int k) {
        int left = 1;
        int right = nums.length;
        int minLength = -1;

        // Binary search on the length of subarray
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (hasValidSubarray(nums, k, mid)) {
                minLength = mid;
                right = mid - 1; // Try to find smaller length
            } else {
                left = mid + 1; // Try larger length
            }
        }

        return minLength;
    }

    // Checks if there exists a subarray of given length whose bitwise OR is >= k
    private boolean hasValidSubarray(
        int[] nums,
        int targetSum,
        int windowSize
    ) {
        int arrayLength = nums.length;
        int[] bitCounts = new int[32]; // Tracks count of set bits at each position

        // Sliding window approach
        for (int right = 0; right < arrayLength; right++) {
            // Add current number to window
            updateBitCounts(bitCounts, nums[right], 1);

            // Remove leftmost number if window exceeds size
            if (right >= windowSize) {
                updateBitCounts(bitCounts, nums[right - windowSize], -1);
            }

            // Check if current window is valid
            if (
                right >= windowSize - 1 &&
                convertBitCountsToNumber(bitCounts) >= targetSum
            ) {
                return true;
            }
        }
        return false;
    }

    // Updates bit count array when adding/removing a number from window
    private void updateBitCounts(int[] bitCounts, int number, int delta) {
        for (int bitPosition = 0; bitPosition < 32; bitPosition++) {
            // Check if bit is set at current position
            if (((number >> bitPosition) & 1) != 0) {
                bitCounts[bitPosition] += delta;
            }
        }
    }

    // Converts bit count array back to number using OR operation
    private int convertBitCountsToNumber(int[] bitCounts) {
        int number = 0;
        for (int bitPosition = 0; bitPosition < 32; bitPosition++) {
            if (bitCounts[bitPosition] != 0) {
                number |= 1 << bitPosition;
            }
        }
        return number;
    }
}
