package leetcode.dp.lc_1879_minimum_xor_sum_of_two_arrays.java;

// Problem: Minimum XOR Sum of Two Arrays
// Approach 1/1: Easy Java solution using bitmask
// Source: https://leetcode.com/problems/minimum-xor-sum-of-two-arrays/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1879 - Minimum XOR Sum of Two Arrays (Hard)
 *
 * You are given two integer arrays nums1 and nums2 of length n.
 *
 * The XOR sum of the two integer arrays is (nums1[0] XOR nums2[0]) + (nums1[1] XOR nums2[1]) + ... +
 * (nums1[n - 1] XOR nums2[n - 1]) (0-indexed).
 *
 * - For example, the XOR sum of [1,2,3] and [3,2,1] is equal to (1 XOR 3) + (2 XOR 2) + (3 XOR 1) = 2 + 0 +
 * 2 = 4.
 *
 * Rearrange the elements of nums2 such that the resulting XOR sum is minimized.
 *
 * Return the XOR sum after the rearrangement.
 *
 * Example 1:
 *
 * Input: nums1 = [1,2], nums2 = [2,3]
 * Output: 2
 * Explanation: Rearrange nums2 so that it becomes [3,2].
 * The XOR sum is (1 XOR 3) + (2 XOR 2) = 2 + 0 = 2.
 *
 * Example 2:
 *
 * Input: nums1 = [1,0,3], nums2 = [5,3,4]
 * Output: 8
 * Explanation: Rearrange nums2 so that it becomes [5,4,3].
 * The XOR sum is (1 XOR 5) + (0 XOR 4) + (3 XOR 3) = 4 + 4 + 0 = 8.
 *
 * Constraints:
 *
 * - n == nums1.length
 *
 * - n == nums2.length
 *
 * - 1 <= n <= 14
 *
 * - 0 <= nums1[i], nums2[i] <= 10^7
 */
public class Solution1879_MinimumXorSumOfTwoArrays {
    public int minimumXORSum(int[] nums1, int[] nums2) {
        int n = nums1.length;

        int mask = 1<<n;
        int[] dp = new int[mask];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for(int i = 0;i < mask-1;i++){
            int j = Integer.bitCount(i);

            for(int k = 0;k < n;k++){
                if((i & (1<<k)) == 0){
                    dp[i | (1<<k)] = Math.min(dp[i | (1<<k)], dp[i] + (nums1[j] ^ nums2[k]));
                }
            }
        }

        return dp[mask-1];
    }
}
