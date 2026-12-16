package leetcode.math_bits.lc_1317_convert_integer_to_the_sum_of_two_no_zero_integers.java;

// Problem: Convert Integer to the Sum of Two No-Zero Integers
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/convert-integer-to-the-sum-of-two-no-zero-integers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1317 - Convert Integer to the Sum of Two No-Zero Integers (Easy)
 *
 * No-Zero integer is a positive integer that does not contain any 0 in its decimal representation.
 *
 * Given an integer n, return a list of two integers [a, b] where:
 *
 * - a and b are No-Zero integers.
 *
 * - a + b = n
 *
 * The test cases are generated so that there is at least one valid solution. If there are many valid
 * solutions, you can return any of them.
 *
 * Example 1:
 *
 * Input: n = 2
 * Output: [1,1]
 * Explanation: Let a = 1 and b = 1.
 * Both a and b are no-zero integers, and a + b = 2 = n.
 *
 * Example 2:
 *
 * Input: n = 11
 * Output: [2,9]
 * Explanation: Let a = 2 and b = 9.
 * Both a and b are no-zero integers, and a + b = 11 = n.
 * Note that there are other valid answers as [8, 3] that can be accepted.
 *
 * Constraints:
 *
 * - 2 <= n <= 10^4
 */
public class Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach1 {

    public int[] getNoZeroIntegers(int n) {
        for (int A = 1; A < n; ++A) {
            int B = n - A;
            if (
                !String.valueOf(A).contains("0") &&
                !String.valueOf(B).contains("0")
            ) {
                return new int[] { A, B };
            }
        }
        return new int[0];
    }
}
