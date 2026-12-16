package leetcode.heaps.lc_0862_shortest_subarray_with_sum_at_least_k.java;

// Problem: Shortest Subarray with Sum at Least K
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #862 - Shortest Subarray with Sum at Least K (Hard)
 *
 * Given an integer array nums and an integer k, return the length of the shortest non-empty subarray of
 * nums with a sum of at least k. If there is no such subarray, return -1.
 *
 * A subarray is a contiguous part of an array.
 *
 * Example 1:
 *
 * Input: nums = [1], k = 1
 * Output: 1
 *
 * Example 2:
 *
 * Input: nums = [1,2], k = 4
 * Output: -1
 *
 * Example 3:
 *
 * Input: nums = [2,-1,2], k = 3
 * Output: 3
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - -10^5 <= nums[i] <= 10^5
 *
 * - 1 <= k <= 10^9
 */
public class Solution0862_ShortestSubarrayWithSumAtLeastK_Approach1 {

    public int shortestSubarray(int[] nums, int k) {
        int n = nums.length;

        // Initialize result to the maximum possible integer value
        int shortestSubarrayLength = Integer.MAX_VALUE;

        long cumulativeSum = 0;

        // Min-heap to store cumulative sum and its corresponding index
        PriorityQueue<Pair<Long, Integer>> prefixSumHeap = new PriorityQueue<>(
            (a, b) -> Long.compare(a.getKey(), b.getKey())
        );

        // Iterate through the array
        for (int i = 0; i < n; i++) {
            // Update cumulative sum
            cumulativeSum += nums[i];

            // If cumulative sum is already >= k, update shortest length
            if (cumulativeSum >= k) {
                shortestSubarrayLength = Math.min(
                    shortestSubarrayLength,
                    i + 1
                );
            }

            // Remove subarrays from heap that can form a valid subarray
            while (
                !prefixSumHeap.isEmpty() &&
                cumulativeSum - prefixSumHeap.peek().getKey() >= k
            ) {
                // Update shortest subarray length
                shortestSubarrayLength = Math.min(
                    shortestSubarrayLength,
                    i - prefixSumHeap.poll().getValue()
                );
            }

            // Add current cumulative sum and index to heap
            prefixSumHeap.offer(new Pair<>(cumulativeSum, i));
        }

        // Return -1 if no valid subarray found
        return shortestSubarrayLength == Integer.MAX_VALUE
            ? -1
            : shortestSubarrayLength;
    }
}
