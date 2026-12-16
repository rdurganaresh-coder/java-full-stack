package leetcode.dp.lc_0343_integer_break.java;

// Problem: Integer Break
// Approach 2/2: NeetCode Optimal Java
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
public class Solution0343_IntegerBreak_Approach2 {
    public int integerBreak(int n) {
        if (n < 4) return n - 1;

        int res = 1;

        while (n > 4) {
            n -= 3;
            res *= 3;
        } 

        res *= n;
        return res;
    }
}
