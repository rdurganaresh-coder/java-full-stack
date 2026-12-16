package leetcode.arrays.lc_1590_make_sum_divisible_by_p.java;

// Problem: Make Sum Divisible by P
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/make-sum-divisible-by-p/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1590 - Make Sum Divisible by P (Medium)
 *
 * Given an array of positive integers nums, remove the smallest subarray (possibly empty) such that the sum
 * of the remaining elements is divisible by p. It is not allowed to remove the whole array.
 *
 * Return the length of the smallest subarray that you need to remove, or -1 if it's impossible.
 *
 * A subarray is defined as a contiguous block of elements in the array.
 *
 * Example 1:
 *
 * Input: nums = [3,1,4,2], p = 6
 * Output: 1
 * Explanation: The sum of the elements in nums is 10, which is not divisible by 6. We can remove the
 * subarray [4], and the sum of the remaining elements is 6, which is divisible by 6.
 *
 * Example 2:
 *
 * Input: nums = [6,3,5,2], p = 9
 * Output: 2
 * Explanation: We cannot remove a single element to get a sum divisible by 9. The best way is to remove the
 * subarray [5,2], leaving us with [6,3] with sum 9.
 *
 * Example 3:
 *
 * Input: nums = [1,2,3], p = 3
 * Output: 0
 * Explanation: Here the sum is 6. which is already divisible by 3. Thus we do not need to remove anything.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^9
 *
 * - 1 <= p <= 10^9
 */
public class Solution1590_MakeSumDivisibleByP_Approach1 {

    public int minSubarray(int[] nums, int p) {
        int n = nums.length;
        long totalSum = 0;

        // Calculate the total sum
        for (int num : nums) {
            totalSum += num;
        }

        // If the total sum is already divisible by p, no subarray needs to be removed
        if (totalSum % p == 0) return 0;

        int minLen = n; // Initialize minLen to the size of the array

        // Try removing every possible subarray
        for (int start = 0; start < n; ++start) {
            long subSum = 0; // Initialize subarray sum
            for (int end = start; end < n; ++end) {
                subSum += nums[end]; // Calculate the subarray sum

                // Check if removing this subarray makes the remaining sum divisible by p
                long remainingSum = (totalSum - subSum) % p;

                if (remainingSum == 0) {
                    minLen = Math.min(minLen, end - start + 1); // Update the smallest subarray length
                }
            }
        }

        // If no valid subarray is found, return -1
        return minLen == n ? -1 : minLen;
    }
}
