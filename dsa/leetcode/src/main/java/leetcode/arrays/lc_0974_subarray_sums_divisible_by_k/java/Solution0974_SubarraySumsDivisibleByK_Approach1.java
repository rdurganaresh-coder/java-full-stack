package leetcode.arrays.lc_0974_subarray_sums_divisible_by_k.java;

// Problem: Subarray Sums Divisible by K
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/subarray-sums-divisible-by-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #974 - Subarray Sums Divisible by K (Medium)
 *
 * Given an integer array nums and an integer k, return the number of non-empty subarrays that have a sum
 * divisible by k.
 *
 * A subarray is a contiguous part of an array.
 *
 * Example 1:
 *
 * Input: nums = [4,5,0,-2,-3,1], k = 5
 * Output: 7
 * Explanation: There are 7 subarrays with a sum divisible by k = 5:
 * [4, 5, 0, -2, -3, 1], [5], [5, 0], [5, 0, -2, -3], [0], [0, -2, -3], [-2, -3]
 *
 * Example 2:
 *
 * Input: nums = [5], k = 9
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 3 * 10^4
 *
 * - -10^4 <= nums[i] <= 10^4
 *
 * - 2 <= k <= 10^4
 */
public class Solution0974_SubarraySumsDivisibleByK_Approach1 {
    public int subarraysDivByK(int[] nums, int k) {
        int n = nums.length;
        int prefixMod = 0, result = 0;

        // There are k mod groups 0...k-1.
        int[] modGroups = new int[k];
        modGroups[0] = 1;

        for (int num: nums) {
            // Take modulo twice to avoid negative remainders.
            prefixMod = (prefixMod + num % k + k) % k;
            // Add the count of subarrays that have the same remainder as the current
            // one to cancel out the remainders.
            result += modGroups[prefixMod];
            modGroups[prefixMod]++;
        }

        return result;
    }
}
