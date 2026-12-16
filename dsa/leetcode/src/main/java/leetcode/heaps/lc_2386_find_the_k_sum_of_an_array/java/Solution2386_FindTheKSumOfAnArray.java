package leetcode.heaps.lc_2386_find_the_k_sum_of_an_array.java;

// Problem: Find the K-Sum of an Array
// Approach 1/1: Greedy + Heap to generate next greater subset
// Source: https://leetcode.com/problems/find-the-k-sum-of-an-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2386 - Find the K-Sum of an Array (Hard)
 *
 * You are given an integer array nums and a positive integer k. You can choose any subsequence of the array
 * and sum all of its elements together.
 *
 * We define the K-Sum of the array as the k^th largest subsequence sum that can be obtained (not
 * necessarily distinct).
 *
 * Return the K-Sum of the array.
 *
 * A subsequence is an array that can be derived from another array by deleting some or no elements without
 * changing the order of the remaining elements.
 *
 * Note that the empty subsequence is considered to have a sum of 0.
 *
 * Example 1:
 *
 * Input: nums = [2,4,-2], k = 5
 * Output: 2
 * Explanation: All the possible subsequence sums that we can obtain are the following sorted in decreasing
 * order:
 * 6, 4, 4, 2, 2, 0, 0, -2.
 * The 5-Sum of the array is 2.
 *
 * Example 2:
 *
 * Input: nums = [1,-2,3,4,-10,12], k = 16
 * Output: 10
 * Explanation: The 16-Sum of the array is 10.
 *
 * Constraints:
 *
 * - n == nums.length
 *
 * - 1 <= n <= 10^5
 *
 * - -10^9 <= nums[i] <= 10^9
 *
 * - 1 <= k <= min(2000, 2^n)
 */
public class Solution2386_FindTheKSumOfAnArray {
    public long kSum(int[] nums, int k) {
        int n = nums.length;
        long maxSum = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                maxSum += nums[i];
            } else {
                nums[i] = -nums[i];
            }
        }

        Arrays.sort(nums);

        PriorityQueue<long[]> minHeap = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0])); // [sum, index]
        minHeap.add(new long[]{nums[0], 0});
        long sub = 0;
        int processed = 0;
        while (!minHeap.isEmpty()) {
            long[] e = minHeap.poll();
            long sum = e[0];

            processed++;
            if (processed == k - 1) {
                sub = sum;
                break;
            }

            int idx = (int) e[1];
            int nextIdx = idx + 1;
            if (nextIdx < n) {
                minHeap.add(new long[]{sum - nums[idx] + nums[nextIdx], nextIdx});
                minHeap.add(new long[]{sum + nums[nextIdx], nextIdx});
            }
        }
        return maxSum - sub;
    }
}
