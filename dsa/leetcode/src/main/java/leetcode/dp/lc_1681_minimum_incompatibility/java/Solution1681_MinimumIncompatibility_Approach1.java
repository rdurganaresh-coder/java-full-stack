package leetcode.dp.lc_1681_minimum_incompatibility.java;

// Problem: Minimum Incompatibility
// Approach 1/2: Most friendly solution for beginners to learn bitmasking and bitmask DP
// Source: https://leetcode.com/problems/minimum-incompatibility/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1681 - Minimum Incompatibility (Hard)
 *
 * You are given an integer array nums and an integer k. You are asked to distribute this array into k
 * subsets of equal size such that there are no two equal elements in the same subset.
 *
 * A subset's incompatibility is the difference between the maximum and minimum elements in that array.
 *
 * Return the minimum possible sum of incompatibilities of the k subsets after distributing the array
 * optimally, or return -1 if it is not possible.
 *
 * A subset is a group integers that appear in the array with no particular order.
 *
 * Example 1:
 *
 * Input: nums = [1,2,1,4], k = 2
 * Output: 4
 * Explanation: The optimal distribution of subsets is [1,2] and [1,4].
 * The incompatibility is (2-1) + (4-1) = 4.
 * Note that [1,1] and [2,4] would result in a smaller sum, but the first subset contains 2 equal elements.
 *
 * Example 2:
 *
 * Input: nums = [6,3,8,1,3,1,2,2], k = 4
 * Output: 6
 * Explanation: The optimal distribution of subsets is [1,2], [2,3], [6,8], and [1,3].
 * The incompatibility is (2-1) + (3-2) + (8-6) + (3-1) = 6.
 *
 * Example 3:
 *
 * Input: nums = [5,3,3,6,3,3], k = 3
 * Output: -1
 * Explanation: It is impossible to distribute nums into 3 subsets where no two elements are equal in the
 * same subset.
 *
 * Constraints:
 *
 * - 1 <= k <= nums.length <= 16
 *
 * - nums.length is divisible by k
 *
 * - 1 <= nums[i] <= nums.length
 */
public class Solution1681_MinimumIncompatibility_Approach1 {
    public int minimumIncompatibility(int[] nums, int k) {
        Arrays.sort(nums);
        Map<Integer, Integer> map = new HashMap<>();
        int maxF = 0;

        for (int x : nums) {
            map.put(x, map.getOrDefault(x, 0) + 1);
            maxF = Math.max(maxF, map.get(x));
        }

        if (maxF > k)
            return -1;

        int n = nums.length;
        int grpSi = n / k;
        int total = (1 << n);
        Map<Integer, Integer> costM = new HashMap<>(); // (mask, cost)

        for (int mask = 0; mask < total; mask++) {
            if (Integer.bitCount(mask) != grpSi)
                continue;

            Set<Integer> set = new HashSet<>();
            boolean canTake = true;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    if(set.contains(nums[i])) canTake = false;
                    set.add(nums[i]);
                }
            }

            if(!canTake) continue;

            int msb = -1, lsb = -1;

            for (int j = n - 1; j >= 0; j--) {
                if ((mask & (1 << j)) != 0) {
                    msb = j;
                    break;
                }
            }

            for (int j = 0; j < n; j++) {
                if ((mask & (1 << j)) != 0) {
                    lsb = j;
                    break;
                }
            }

            if(lsb == -1 || msb == -1) continue;

            costM.put(mask, nums[msb] - nums[lsb]);

        }

        int[] dp = new int[total];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for(int mask = 0; mask < total; mask++) {
            if(dp[mask] == Integer.MAX_VALUE) continue;

            if(Integer.bitCount(mask) % grpSi != 0) continue;

            for(int subMask: costM.keySet()) {
                if((mask & subMask) != 0) continue;

                int nMask = (mask | subMask);
                dp[nMask] = Math.min(dp[nMask], dp[mask] + costM.get(subMask));
            }
        }

        return dp[total-1] == Integer.MAX_VALUE ? -1 : dp[total-1];
    }
}
