package leetcode.math_bits.lc_1390_four_divisors.java;

// Problem: Four Divisors
// Approach 3/3: From Brute Force to Optimal 🚀 | 4 Approaches Explained | Math + √N Optimization
// Source: https://leetcode.com/problems/four-divisors/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1390 - Four Divisors (Medium)
 *
 * Given an integer array nums, return the sum of divisors of the integers in that array that have exactly
 * four divisors. If there is no such integer in the array, return 0.
 *
 * Example 1:
 *
 * Input: nums = [21,4,7]
 * Output: 32
 * Explanation:
 * 21 has 4 divisors: 1, 3, 7, 21
 * 4 has 3 divisors: 1, 2, 4
 * 7 has 2 divisors: 1, 7
 * The answer is the sum of divisors of 21 only.
 *
 * Example 2:
 *
 * Input: nums = [21,21]
 * Output: 64
 *
 * Example 3:
 *
 * Input: nums = [1,2,3,4,5]
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^4
 *
 * - 1 <= nums[i] <= 10^5
 */
public class Solution1390_FourDivisors_Approach3 {
    public int sumFourDivisors(int[] nums) {
        // Stores final sum of all valid numbers
        int total = 0;

        // Loop through each number in the array
        for (int x : nums) {
            int cnt = 0;  // number of divisors
            int sum = 0;  // sum of divisors

            // Try all numbers from 1 to x
            for (int d = 1; d <= x; d++) {
                // If d divides x, it's a divisor
                if (x % d == 0) {
                    cnt++;     // increment divisor count
                    sum += d;  // add divisor
                }
            }

            // Add sum only if exactly 4 divisors exist
            if (cnt == 4) total += sum;
        }

        // Return the final result
        return total;
    }
}
