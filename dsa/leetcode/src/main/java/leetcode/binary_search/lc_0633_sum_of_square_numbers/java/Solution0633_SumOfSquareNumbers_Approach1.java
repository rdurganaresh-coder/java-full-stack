package leetcode.binary_search.lc_0633_sum_of_square_numbers.java;

// Problem: Sum of Square Numbers
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/sum-of-square-numbers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #633 - Sum of Square Numbers (Medium)
 *
 * Given a non-negative integer c, decide whether there're two integers a and b such that a^2 + b^2 = c.
 *
 * Example 1:
 *
 * Input: c = 5
 * Output: true
 * Explanation: 1 * 1 + 2 * 2 = 5
 *
 * Example 2:
 *
 * Input: c = 3
 * Output: false
 *
 * Constraints:
 *
 * - 0 <= c <= 2^31 - 1
 */
public class Solution0633_SumOfSquareNumbers_Approach1 {

    public boolean judgeSquareSum(int c) {
        for (long a = 0; a * a <= c; a++) {
            for (long b = 0; b * b <= c; b++) {
                if (a * a + b * b == c) return true;
            }
        }
        return false;
    }
}
