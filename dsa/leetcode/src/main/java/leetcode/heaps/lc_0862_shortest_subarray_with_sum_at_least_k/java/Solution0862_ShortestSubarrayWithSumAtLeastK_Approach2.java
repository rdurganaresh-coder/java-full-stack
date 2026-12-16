package leetcode.heaps.lc_0862_shortest_subarray_with_sum_at_least_k.java;

// Problem: Shortest Subarray with Sum at Least K
// Approach 2/3: Official Editorial #2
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
public class Solution0862_ShortestSubarrayWithSumAtLeastK_Approach2 {

    public int shortestSubarray(int[] nums, int k) {
        int n = nums.length;

        // Stack-like list to store cumulative sums and their indices
        List<Pair<Long, Integer>> cumulativeSumStack = new ArrayList<>();
        cumulativeSumStack.add(new Pair<>(0L, -1));

        long runningCumulativeSum = 0;
        int shortestSubarrayLength = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            // Update cumulative sum
            runningCumulativeSum += nums[i];

            // Remove entries from stack that are larger than current cumulative sum
            while (
                !cumulativeSumStack.isEmpty() &&
                runningCumulativeSum <=
                cumulativeSumStack.get(cumulativeSumStack.size() - 1).getKey()
            ) {
                cumulativeSumStack.remove(cumulativeSumStack.size() - 1);
            }

            // Add current cumulative sum and index to stack
            cumulativeSumStack.add(new Pair<>(runningCumulativeSum, i));

            int candidateIndex = findCandidateIndex(
                cumulativeSumStack,
                runningCumulativeSum - k
            );

            // If a valid candidate is found, update the shortest subarray length
            if (candidateIndex != -1) {
                shortestSubarrayLength = Math.min(
                    shortestSubarrayLength,
                    i - cumulativeSumStack.get(candidateIndex).getValue()
                );
            }
        }

        // Return -1 if no valid subarray found
        return shortestSubarrayLength == Integer.MAX_VALUE
            ? -1
            : shortestSubarrayLength;
    }

    // Binary search to find the largest index where cumulative sum is <= target
    private int findCandidateIndex(
        List<Pair<Long, Integer>> nums,
        long target
    ) {
        int left = 0, right = nums.size() - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums.get(mid).getKey() <= target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return right;
    }
}
