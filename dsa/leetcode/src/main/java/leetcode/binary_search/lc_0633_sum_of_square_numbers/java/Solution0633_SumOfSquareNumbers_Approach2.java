package leetcode.binary_search.lc_0633_sum_of_square_numbers.java;

// Problem: Sum of Square Numbers
// Approach 2/3: Official Editorial #2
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
public class Solution0633_SumOfSquareNumbers_Approach2 {

    public boolean judgeSquareSum(int c) {
        for (long a = 0; a * a <= c; a++) {
            int b = c - (int) (a * a);
            int i = 1, sum = 0;
            while (sum < b) {
                sum += i;
                i += 2;
            }
            if (sum == b) return true;
        }
        return false;
    }
}
