package leetcode.math_bits.lc_0007_reverse_integer.java;

// Problem: Reverse Integer
// Approach 3/3: [Beats 100%🔥] | Recursive Method in Easy Form 🚀 | C++, Java, Python3, JavaScript
// Source: https://leetcode.com/problems/reverse-integer/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #7 - Reverse Integer (Medium)
 *
 * Given a signed 32-bit integer x, return x with its digits reversed. If reversing x causes the value to go
 * outside the signed 32-bit integer range [-2^31, 2^31 - 1], then return 0.
 *
 * Assume the environment does not allow you to store 64-bit integers (signed or unsigned).
 *
 * Example 1:
 *
 * Input: x = 123
 * Output: 321
 *
 * Example 2:
 *
 * Input: x = -123
 * Output: -321
 *
 * Example 3:
 *
 * Input: x = 120
 * Output: 21
 *
 * Constraints:
 *
 * - -2^31 <= x <= 2^31 - 1
 */
public class Solution0007_ReverseInteger_Approach3 {
    public int reverse(int x) {
        return solution(x, 0);
    }

    public int solution(int x, int rev) {
        if (x == 0) return rev;
        if (rev > Integer.MAX_VALUE / 10 || rev < Integer.MIN_VALUE / 10) return 0;

        int rem = x % 10;
        x = x / 10;
        rev = rev * 10 + rem;

        return solution(x, rev);
    }
}
