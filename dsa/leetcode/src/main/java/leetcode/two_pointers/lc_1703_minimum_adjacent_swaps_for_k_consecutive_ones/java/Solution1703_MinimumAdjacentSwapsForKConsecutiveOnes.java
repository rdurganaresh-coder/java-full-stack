package leetcode.two_pointers.lc_1703_minimum_adjacent_swaps_for_k_consecutive_ones.java;

// Problem: Minimum Adjacent Swaps for K Consecutive Ones
// Approach 1/1: Solution : 1703. Minimum Adjacent Swaps for K Consecutive Ones, Beats 100% 🔥📈👾 
// Source: https://leetcode.com/problems/minimum-adjacent-swaps-for-k-consecutive-ones/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1703 - Minimum Adjacent Swaps for K Consecutive Ones (Hard)
 *
 * You are given an integer array, nums, and an integer k. nums comprises of only 0's and 1's. In one move,
 * you can choose two adjacent indices and swap their values.
 *
 * Return the minimum number of moves required so that nums has k consecutive 1's.
 *
 * Example 1:
 *
 * Input: nums = [1,0,0,1,0,1], k = 2
 * Output: 1
 * Explanation: In 1 move, nums could be [1,0,0,0,1,1] and have 2 consecutive 1's.
 *
 * Example 2:
 *
 * Input: nums = [1,0,0,0,0,0,1,1], k = 3
 * Output: 5
 * Explanation: In 5 moves, the leftmost 1 can be shifted right until nums = [0,0,0,0,0,1,1,1].
 *
 * Example 3:
 *
 * Input: nums = [1,1,0,1], k = 2
 * Output: 0
 * Explanation: nums already has 2 consecutive 1's.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - nums[i] is 0 or 1.
 *
 * - 1 <= k <= sum(nums)
 */
public class Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes {
    public int minMoves(int[] nums, int k) {
        int n = nums.length;
        int[] pos = new int[n];
        int m = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] == 1) 
                pos[m++] = i;
        }
        for (int i = 0; i < m; i++) 
            pos[i] = pos[i] - i;

        long[] prefixSum = new long[m + 1];

        for (int i = 0; i < m; i++) 
            prefixSum[i + 1] = prefixSum[i] + pos[i];

        long answer = Long.MAX_VALUE;
        for (int i = 0; i + k <= m; i++) {
            int mid = i + k / 2;
            long median = pos[mid];
            long left = median * (mid - i) - (prefixSum[mid] - prefixSum[i]);
            long right = (prefixSum[i + k] - prefixSum[mid + 1]) - median * (i + k - mid - 1);
            long cost = left + right;
            answer = Math.min(answer, cost);
        }

        return (int) answer;
    }
}
