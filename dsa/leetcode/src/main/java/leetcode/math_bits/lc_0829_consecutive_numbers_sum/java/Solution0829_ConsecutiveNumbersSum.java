package leetcode.math_bits.lc_0829_consecutive_numbers_sum.java;

// Problem: Consecutive Numbers Sum
// Approach 1/1: ☕ 🧮 Java+Math (triangular numbers) explained: simple/short/fast
// Source: https://leetcode.com/problems/consecutive-numbers-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #829 - Consecutive Numbers Sum (Hard)
 *
 * Given an integer n, return the number of ways you can write n as the sum of consecutive positive integers.
 *
 * Example 1:
 *
 * Input: n = 5
 * Output: 2
 * Explanation: 5 = 2 + 3
 *
 * Example 2:
 *
 * Input: n = 9
 * Output: 3
 * Explanation: 9 = 4 + 5 = 2 + 3 + 4
 *
 * Example 3:
 *
 * Input: n = 15
 * Output: 4
 * Explanation: 15 = 8 + 7 = 4 + 5 + 6 = 1 + 2 + 3 + 4 + 5
 *
 * Constraints:
 *
 * - 1 <= n <= 10^9
 */
public class Solution0829_ConsecutiveNumbersSum {

    public int consecutiveNumbersSum(int n) {
        // Note: 8n can overflow int for problem bounds.
        // So cast to double before multiplying by 8.
	    final double eightN = (8d * ((double) n));
        final double maxM = (-1d + Math.sqrt(1d + eightN)) / 2d;
        final int maxTriangularIndex = (int) Math.floor(maxM);
        // Start with 1 as a known valid case.
        int ways = 1;
        int triangular = 1;
        // Check consecutive number counts up to maxTriangular.
        for (int m = 2; m <= maxTriangularIndex; ++m) {
            triangular += m;
            final int difference = n - triangular;
            if ((difference % m) == 0) {
                ways++;
            }
        }
        return ways;
    }

}
