package leetcode.dp.lc_0343_integer_break.java;

// Problem: Integer Break
// Approach 1/2: 【Video】Give me 10 minutes - How we think about a solution - No difficult mathematics
// Source: https://leetcode.com/problems/integer-break/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #343 - Integer Break (Medium)
 *
 * Given an integer n, break it into the sum of k positive integers, where k >= 2, and maximize the product
 * of those integers.
 *
 * Return the maximum product you can get.
 *
 * Example 1:
 *
 * Input: n = 2
 * Output: 1
 * Explanation: 2 = 1 + 1, 1 x 1 = 1.
 *
 * Example 2:
 *
 * Input: n = 10
 * Output: 36
 * Explanation: 10 = 3 + 3 + 4, 3 x 3 x 4 = 36.
 *
 * Constraints:
 *
 * - 2 <= n <= 58
 */
public class Solution0343_IntegerBreak_Approach1 {
    public int integerBreak(int n) {
       if (n == 2) {
            return 1;
        }
        if (n == 3) {
            return 2;
        }

        // Try to divide n into as many threes as possible
        int threes = n / 3;
        int remainder = n % 3;

        if (remainder == 1) {
            threes -= 1; // remove 3 * 1
            remainder = 4; // create 2 * 2
        } else if (remainder == 0) {
            remainder = 1; // when remainder is 0, set 1 which doesn't affect your answer.
        }

        return (int) (Math.pow(3, threes) * remainder);        
    }
}
