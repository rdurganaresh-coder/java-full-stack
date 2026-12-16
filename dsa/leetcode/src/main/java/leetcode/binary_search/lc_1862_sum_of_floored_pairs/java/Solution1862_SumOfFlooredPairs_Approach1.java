package leetcode.binary_search.lc_1862_sum_of_floored_pairs.java;

// Problem: Sum of Floored Pairs
// Approach 1/3: This Floor Sum Problem Made Me Rethink Prefix Sums 🤯 
// Source: https://leetcode.com/problems/sum-of-floored-pairs/

import java.util.*;

// T.C: O(maxVal * log(maxVal))
// S.C: O(maxVal)
/**
 * [PROBLEM STATEMENT]
 * #1862 - Sum of Floored Pairs (Hard)
 *
 * Given an integer array nums, return the sum of floor(nums[i] / nums[j]) for all pairs of indices 0 <= i,
 * j < nums.length in the array. Since the answer may be too large, return it modulo 10^9 + 7.
 *
 * The floor() function returns the integer part of the division.
 *
 * Example 1:
 *
 * Input: nums = [2,5,9]
 * Output: 10
 * Explanation:
 * floor(2 / 5) = floor(2 / 9) = floor(5 / 9) = 0
 * floor(2 / 2) = floor(5 / 5) = floor(9 / 9) = 1
 * floor(5 / 2) = 2
 * floor(9 / 2) = 4
 * floor(9 / 5) = 1
 * We calculate the floor of the division for every pair of indices in the array then sum them up.
 *
 * Example 2:
 *
 * Input: nums = [7,7,7,7,7,7,7]
 * Output: 49
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^5
 */
public class Solution1862_SumOfFlooredPairs_Approach1 {
    public int sumOfFlooredPairs(int[] nums) {
        long MOD = 1_000_000_007;
        int maxi = 100_001;
        int n = nums.length;

        long[] freq = new long[2 * maxi + 1];
        long maxVal = 0;

        // freq and maximum number
        for (int num : nums) {
            freq[num]++;
            maxVal = Math.max(maxVal, num);
        }

        // prefix sum
        for (int i = 1; i <= 2 * maxi; i++) {
            freq[i] += freq[i - 1];   // freq[i] = number of elements <= i
        }

        long sum = 0;
        for (int num = 1; num <= maxVal; num++) {
            if (freq[num] == freq[num - 1]) continue;  // skip numbers not in nums

            long countNum = freq[num] - freq[num - 1];  // frequency of num
            long floorValue = 1;

            while (floorValue * num <= maxVal) {
                long left = floorValue * num;
                long right = Math.min((floorValue + 1) * num - 1, maxVal);

                long countInRange = freq[(int)right] - freq[(int)left - 1];
                sum = (sum + (countNum * floorValue % MOD) * countInRange % MOD) % MOD;

                floorValue++;
            }
        }

        return (int)sum;
    }
}
