package leetcode.math_bits.lc_1680_concatenation_of_consecutive_binary_numbers.java;

// Problem: Concatenation of Consecutive Binary Numbers
// Approach 1/3: Efficient Binary Concatenation Using Bit Manipulation and Power-of-Two Bit Tracking
// Source: https://leetcode.com/problems/concatenation-of-consecutive-binary-numbers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1680 - Concatenation of Consecutive Binary Numbers (Medium)
 *
 * Given an integer n, return the decimal value of the binary string formed by concatenating the binary
 * representations of 1 to n in order, modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: n = 1
 * Output: 1
 * Explanation: "1" in binary corresponds to the decimal value 1.
 *
 * Example 2:
 *
 * Input: n = 3
 * Output: 27
 * Explanation: In binary, 1, 2, and 3 corresponds to "1", "10", and "11".
 * After concatenating them, we have "11011", which corresponds to the decimal value 27.
 *
 * Example 3:
 *
 * Input: n = 12
 * Output: 505379714
 * Explanation: The concatenation results in "1101110010111011110001001101010111100".
 * The decimal value of that is 118505380540.
 * After modulo 10^9 + 7, the result is 505379714.
 *
 * Constraints:
 *
 * - 1 <= n <= 10^5
 */
public class Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach1 {
    public int concatenatedBinary(int n) {
        final int MOD = 1_000_000_007;
        long res = 0;
        int bits = 0;

        for(int i=1; i<=n; i++){
            if((i & (i-1)) == 0) bits++;
            res = ((res<<bits) | i) % MOD;
        }
        return (int)res;
    }
}
