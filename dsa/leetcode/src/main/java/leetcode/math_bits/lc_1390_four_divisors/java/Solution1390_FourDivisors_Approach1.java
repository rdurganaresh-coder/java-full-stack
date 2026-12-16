package leetcode.math_bits.lc_1390_four_divisors.java;

// Problem: Four Divisors
// Approach 1/3: Official Editorial #1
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
public class Solution1390_FourDivisors_Approach1 {

    public int sumFourDivisors(int[] nums) {
        int ans = 0;
        for (int num : nums) {
            // factorCnt: number of factors
            // factorSum: sum of factors
            int factorCnt = 0;
            int factorSum = 0;
            for (int i = 1; i * i <= num; ++i) {
                if (num % i == 0) {
                    ++factorCnt;
                    factorSum += i;
                    // check if i and num/i are equal; 
                    // if not, consider num/i as a new factor.
                    if (i * i != num) { 
                        ++factorCnt;
                        factorSum += num / i;
                    }
                }
            }
            if (factorCnt == 4) {
                ans += factorSum;
            }
        }
        return ans;
    }
}
