package leetcode.stacks_queues.lc_3430_maximum_and_minimum_sums_of_at_most_size_k_subarrays.java;

// Problem: Maximum and Minimum Sums of at Most Size K Subarrays
// Approach 3/3: (Monotonic Stack + Mathematical Counting) — O(n) Time, O(n) Space O(n)
// Source: https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subarrays/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3430 - Maximum and Minimum Sums of at Most Size K Subarrays (Hard)
 *
 * You are given an integer array nums and a positive integer k. Return the sum of the maximum and minimum
 * elements of all subarrays with at most k elements.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3], k = 2
 *
 * Output: 20
 *
 * Explanation:
 *
 * The subarrays of nums with at most 2 elements are:
 *
 * Subarray |
 * Minimum |
 * Maximum |
 * Sum |
 *
 * [1] |
 * 1 |
 * 1 |
 * 2 |
 *
 * [2] |
 * 2 |
 * 2 |
 * 4 |
 *
 * [3] |
 * 3 |
 * 3 |
 * 6 |
 *
 * [1, 2] |
 * 1 |
 * 2 |
 * 3 |
 *
 * [2, 3] |
 * 2 |
 * 3 |
 * 5 |
 *
 * Final Total |
 *   |
 *   |
 * 20 |
 *
 * The output would be 20.
 *
 * Example 2:
 *
 * Input: nums = [1,-3,1], k = 2
 *
 * Output: -6
 *
 * Explanation:
 *
 * The subarrays of nums with at most 2 elements are:
 *
 * Subarray |
 * Minimum |
 * Maximum |
 * Sum |
 *
 * [1] |
 * 1 |
 * 1 |
 * 2 |
 *
 * [-3] |
 * -3 |
 * -3 |
 * -6 |
 *
 * [1] |
 * 1 |
 * 1 |
 * 2 |
 *
 * [1, -3] |
 * -3 |
 * 1 |
 * -2 |
 *
 * [-3, 1] |
 * -3 |
 * 1 |
 * -2 |
 *
 * Final Total |
 *   |
 *   |
 * -6 |
 *
 * The output would be -6.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 80000
 *
 * - 1 <= k <= nums.length
 *
 * - -10^6 <= nums[i] <= 10^6
 */
public class Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach3 {
    public long minMaxSubarraySum(int[] nums, int k) {
        int n = nums.length;
        long totalMax = sumOfExtremes(nums, k, true);
        long totalMin = sumOfExtremes(nums, k, false);
        return totalMax + totalMin;
    }

    private long sumOfExtremes(int[] A, int k, boolean isMax) {
        int n = A.length;
        int[] left = new int[n], right = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && (isMax ? A[stack.peek()] < A[i] : A[stack.peek()] > A[i])) {
                right[stack.pop()] = i;
            }
            left[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        Arrays.fill(right, n);
        long res = 0;
        for (int i = 0; i < n; i++) {
            int L = i - left[i], R = right[i] - i;
            long cnt = count(L + R, k) - count(L, k) - count(R, k);
            res += cnt * (isMax ? A[i] : -A[i]);
        }
        return isMax ? res : res;
    }

    private long count(int x, int k) {
        if (x <= k) return (long)x * (x - 1) / 2;
        return (long)(x - 1 + x - k) * k / 2;
    }
}
