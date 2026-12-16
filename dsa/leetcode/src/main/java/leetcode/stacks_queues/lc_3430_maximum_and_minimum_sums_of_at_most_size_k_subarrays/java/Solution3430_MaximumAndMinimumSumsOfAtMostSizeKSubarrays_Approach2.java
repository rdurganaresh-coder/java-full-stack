package leetcode.stacks_queues.lc_3430_maximum_and_minimum_sums_of_at_most_size_k_subarrays.java;

// Problem: Maximum and Minimum Sums of at Most Size K Subarrays
// Approach 2/3: Java , Python & Javascript solution || Beats 100 % || Detailed Explanation Given ||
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
public class Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach2 {
    public long minMaxSubarraySum(int[] nums, int k) {
        int n = nums.length;
        return process(nums, k, true) + process(nums, k, false);
    }

    private long process(int[] nums, int k, boolean isMax) {
        int n = nums.length;
        Deque<Integer> stack = new ArrayDeque<>();
        long result = 0;

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || (isMax ? nums[stack.peek()] <= nums[i] : nums[stack.peek()] >= nums[i]))) {
                int curr = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;

                long L = curr - left;
                long R = right - curr;

                result += nums[curr] * calculateContribution(L, R, k);
            }
            if (i < n) stack.push(i);
        }

        return result;
    }

    private long calculateContribution(long L, long R, int k) {
        if (L <= 0 || R <= 0) return 0;

        long total = 0;
        long X0 = (long) k - R;

        long leftCount = 0;
        if (X0 >= 0) {
            leftCount = Math.min(L, X0 + 1);
        }
        total += R * leftCount;

        long startX = leftCount;
        long endX = L - 1;
        if (startX <= endX) {
            long realEnd = Math.min(endX, (long) k - 1);
            if (startX <= realEnd) {
                long count = realEnd - startX + 1;
                long a = startX;
                long b = realEnd;
                long sumX = (b * (b + 1) / 2) - ((a - 1) * a / 2);
                total += (long) k * count - sumX;
            }
        }

        return Math.max(total, 0);
    }
}
