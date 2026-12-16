package leetcode.stacks_queues.lc_3430_maximum_and_minimum_sums_of_at_most_size_k_subarrays.java;

// Problem: Maximum and Minimum Sums of at Most Size K Subarrays
// Approach 1/3: Mono Stack | O(n) | Runtime: 60ms | Beats 100%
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
public class Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach1 {
    public long minMaxSubarraySum(int[] nums, int k) {
        return minOrMaxSum(nums, k, true) + minOrMaxSum(nums, k, false);
    }

    private long minOrMaxSum(int[] nums, int k, boolean isMin) {
        long sum = 0L;
        int n = nums.length;
        LinkedList<Integer> stack = new LinkedList<>();
        stack.addFirst(-1);

        for (int i = 0; i <= n; i++) {
            while (stack.peekFirst() != -1 &&
                (i == n ||
                 (isMin && nums[stack.peekFirst()] >= nums[i]) || 
                 (!isMin && nums[stack.peekFirst()] <= nums[i]))) {
                
                int middle = stack.removeFirst();
                int left = stack.peekFirst() + 1;
                int right = i - 1;
                int minLeft = Math.max(left, middle - k + 1);
                int maxRight = Math.min(middle + k - 1, right);
                long subArrayCount = 0L;

                if (maxRight - minLeft < k) {
                    // Can ignore k in this case
                    // => subArrayCount = (numOfLeftElements + 1) * (numOfRightElements + 1)
                    subArrayCount = (middle - minLeft + 1L) * (maxRight - middle + 1L);
                } else {
                    // To optimize performance, compare the number of possible left boundaries and
                    // right boundaries. Choose the side with fewer elements to minimize computation.
                    if (middle - minLeft < maxRight - middle) {
                        // Count subarrays starting from l
                        for (int l = minLeft; l <= middle; l++) {
                            int maxR = Math.min(right, l + k - 1);
                            subArrayCount += Math.max(maxR - middle + 1, 0);
                        }
                    } else {
                        // Count subarrays ending at r
                        for (int r = middle; r <= maxRight; r++) {
                            int minL = Math.max(r - k + 1, left);
                            subArrayCount += Math.max(middle - minL + 1, 0);
                        }
                    }
                }

                sum += subArrayCount * nums[middle];
            }
            stack.addFirst(i);
        }

        return sum;
    }
}
