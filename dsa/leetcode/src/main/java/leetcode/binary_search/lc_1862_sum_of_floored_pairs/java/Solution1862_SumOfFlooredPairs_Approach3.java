package leetcode.binary_search.lc_1862_sum_of_floored_pairs.java;

// Problem: Sum of Floored Pairs
// Approach 3/3: JAVA
// Source: https://leetcode.com/problems/sum-of-floored-pairs/

import java.util.*;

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
public class Solution1862_SumOfFlooredPairs_Approach3 {
    public int sumOfFlooredPairs(int[] nums) {
        int N = (int) 1e5; // Maximum possible value in nums
        int mod = (int) 1e9 + 7; // Modulo value

        // Step 1: Create a frequency map to count occurrences of each number
        int[] frequencyMap = new int[N + 1];
        for (int num : nums) {
            frequencyMap[num]++;
        }

        // Step 2: Create a prefix sum array for the frequency map
        int[] prefixFreq = new int[N + 1];
        for (int i = 1; i <= N; i++) {
            prefixFreq[i] = prefixFreq[i - 1] + frequencyMap[i];
        }

        long total = 0; // Variable to store the final result

        // Step 3: Iterate through all possible numbers in the frequency map
        for (int i = 1; i <= N; i++) {
            if (frequencyMap[i] == 0) continue; // Skip if the number doesn't exist in nums

            long sum = 0; // Variable to store the sum of floor divisions for the current number i

            // Step 4: Iterate through all multiples of i
            for (int j = 1; i * j <= N; j++) {
                int lower = i * j - 1; // Lower bound of the range
                int upper = i * (j + 1) - 1; // Upper bound of the range

                // Step 5: Calculate the count of numbers in the range [lower + 1, upper]
                int count = prefixFreq[Math.min(N, upper)] - prefixFreq[lower];

                // Step 6: Add the contribution of this range to the sum
                sum += (long) count * j;
            }

            // Step 7: Multiply the sum by the frequency of i and add it to the total
            total = (total + (sum % mod) * frequencyMap[i]) % mod;
        }

        return (int) total; // Return the result modulo 1e9 + 7
    }
}
