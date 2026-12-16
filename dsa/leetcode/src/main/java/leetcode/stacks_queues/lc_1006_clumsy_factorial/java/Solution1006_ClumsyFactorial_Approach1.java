package leetcode.stacks_queues.lc_1006_clumsy_factorial.java;

// Problem: Clumsy Factorial
// Approach 1/3: 💤 You don't understand? You'll understand NOW! 💤
// Source: https://leetcode.com/problems/clumsy-factorial/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1006 - Clumsy Factorial (Medium)
 *
 * The factorial of a positive integer n is the product of all positive integers less than or equal to n.
 *
 * - For example, factorial(10) = 10 * 9 * 8 * 7 * 6 * 5 * 4 * 3 * 2 * 1.
 *
 * We make a clumsy factorial using the integers in decreasing order by swapping out the multiply operations
 * for a fixed rotation of operations with multiply '*', divide '/', add '+', and subtract '-' in this
 * order.
 *
 * - For example, clumsy(10) = 10 * 9 / 8 + 7 - 6 * 5 / 4 + 3 - 2 * 1.
 *
 * However, these operations are still applied using the usual order of operations of arithmetic. We do all
 * multiplication and division steps before any addition or subtraction steps, and multiplication and
 * division steps are processed left to right.
 *
 * Additionally, the division that we use is floor division such that 10 * 9 / 8 = 90 / 8 = 11.
 *
 * Given an integer n, return the clumsy factorial of n.
 *
 * Example 1:
 *
 * Input: n = 4
 * Output: 7
 * Explanation: 7 = 4 * 3 / 2 + 1
 *
 * Example 2:
 *
 * Input: n = 10
 * Output: 12
 * Explanation: 12 = 10 * 9 / 8 + 7 - 6 * 5 / 4 + 3 - 2 * 1
 *
 * Constraints:
 *
 * - 1 <= n <= 10^4
 */
public class Solution1006_ClumsyFactorial_Approach1 {
    public int clumsy(int N) {
        if (N == 1) return 1;
        if (N == 2) return 2;
        if (N == 3) return 6;
        if (N == 4) return 7;

        if (N % 4 == 0) return N + 1;
        if (N % 4 <= 2) return N + 2;
        return N - 1;
    }
}
