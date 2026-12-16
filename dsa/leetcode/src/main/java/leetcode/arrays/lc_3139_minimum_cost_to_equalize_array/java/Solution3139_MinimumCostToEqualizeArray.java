package leetcode.arrays.lc_3139_minimum_cost_to_equalize_array.java;

// Problem: Minimum Cost to Equalize Array
// Approach 1/1: 🚀 [C++/Python/Java] Clean O(N) Greedy Pairing & Bounded Target Search | 100% Speed ⚡
// Source: https://leetcode.com/problems/minimum-cost-to-equalize-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3139 - Minimum Cost to Equalize Array (Hard)
 *
 * You are given an integer array nums and two integers cost1 and cost2. You are allowed to perform either
 * of the following operations any number of times:
 *
 * - Choose an index i from nums and increase nums[i] by 1 for a cost of cost1.
 *
 * - Choose two different indices i, j, from nums and increase nums[i] and nums[j] by 1 for a cost of cost2.
 *
 * Return the minimum cost required to make all elements in the array equal.
 *
 * Since the answer may be very large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: nums = [4,1], cost1 = 5, cost2 = 2
 *
 * Output: 15
 *
 * Explanation:
 *
 * The following operations can be performed to make the values equal:
 *
 * - Increase nums[1] by 1 for a cost of 5. nums becomes [4,2].
 *
 * - Increase nums[1] by 1 for a cost of 5. nums becomes [4,3].
 *
 * - Increase nums[1] by 1 for a cost of 5. nums becomes [4,4].
 *
 * The total cost is 15.
 *
 * Example 2:
 *
 * Input: nums = [2,3,3,3,5], cost1 = 2, cost2 = 1
 *
 * Output: 6
 *
 * Explanation:
 *
 * The following operations can be performed to make the values equal:
 *
 * - Increase nums[0] and nums[1] by 1 for a cost of 1. nums becomes [3,4,3,3,5].
 *
 * - Increase nums[0] and nums[2] by 1 for a cost of 1. nums becomes [4,4,4,3,5].
 *
 * - Increase nums[0] and nums[3] by 1 for a cost of 1. nums becomes [5,4,4,4,5].
 *
 * - Increase nums[1] and nums[2] by 1 for a cost of 1. nums becomes [5,5,5,4,5].
 *
 * - Increase nums[3] by 1 for a cost of 2. nums becomes [5,5,5,5,5].
 *
 * The total cost is 6.
 *
 * Example 3:
 *
 * Input: nums = [3,5,3], cost1 = 1, cost2 = 3
 *
 * Output: 4
 *
 * Explanation:
 *
 * The following operations can be performed to make the values equal:
 *
 * - Increase nums[0] by 1 for a cost of 1. nums becomes [4,5,3].
 *
 * - Increase nums[0] by 1 for a cost of 1. nums becomes [5,5,3].
 *
 * - Increase nums[2] by 1 for a cost of 1. nums becomes [5,5,4].
 *
 * - Increase nums[2] by 1 for a cost of 1. nums becomes [5,5,5].
 *
 * The total cost is 4.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^6
 *
 * - 1 <= cost1 <= 10^6
 *
 * - 1 <= cost2 <= 10^6
 */
public class Solution3139_MinimumCostToEqualizeArray {
    public int minCostToEqualizeArray(int[] nums, int cost1, int cost2) {
        int n = nums.length;
        if (n <= 1) return 0;

        int minVal = Integer.MAX_VALUE, maxVal = Integer.MIN_VALUE;
        long sumNums = 0;
        for (int x : nums) {
            minVal = Math.min(minVal, x);
            maxVal = Math.max(maxVal, x);
            sumNums += x;
        }

        long MOD = 1_000_000_007L;
        if (2L * cost1 <= cost2 || n <= 2) {
            long totalOps = (long) n * maxVal - sumNums;
            return (int) ((totalOps % MOD * cost1) % MOD);
        }

        long ans = Long.MAX_VALUE;
        long tBal = Math.max((long) maxVal, (sumNums - 2L * minVal + (n - 2) - 1) / (n - 2));
        long maxT = Math.min(2L * maxVal, tBal + 2L);

        for (long T = maxVal; T <= maxT; T++) {
            long S = (long) n * T - sumNums;
            long dMax = T - minVal;
            long sOther = S - dMax;
            long cost = (dMax > sOther)
                ? (sOther * cost2 + (dMax - sOther) * cost1)
                : ((S / 2) * cost2 + (S % 2) * cost1);
            ans = Math.min(ans, cost);
        }

        return (int) (ans % MOD);
    }
}
