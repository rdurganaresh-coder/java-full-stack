package leetcode.math_bits.lc_0172_factorial_trailing_zeroes.java;

// Problem: Factorial Trailing Zeroes
// Approach 2/2: ✅ 🔥 BEATS 100% PROOF🔥|| 💡 CONCISE CODE ✅ || 🌟 JAVA || 🧑‍💻 BEGINNER FREINDLY
// Source: https://leetcode.com/problems/factorial-trailing-zeroes/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #172 - Factorial Trailing Zeroes (Medium)
 *
 * Given an integer n, return the number of trailing zeroes in n!.
 *
 * Note that n! = n * (n - 1) * (n - 2) * ... * 3 * 2 * 1.
 *
 * Example 1:
 *
 * Input: n = 3
 * Output: 0
 * Explanation: 3! = 6, no trailing zero.
 *
 * Example 2:
 *
 * Input: n = 5
 * Output: 1
 * Explanation: 5! = 120, one trailing zero.
 *
 * Example 3:
 *
 * Input: n = 0
 * Output: 0
 *
 * Constraints:
 *
 * - 0 <= n <= 10^4
 *
 * Follow up: Could you write a solution that works in logarithmic time complexity?
 */
public class Solution0172_FactorialTrailingZeroes_Approach2 {
    public int trailingZeroes(int n) {
        int cnt = 0;

        while (n > 0) {
            n /= 5;
            cnt += n;
        }

        return cnt;
    }
}
