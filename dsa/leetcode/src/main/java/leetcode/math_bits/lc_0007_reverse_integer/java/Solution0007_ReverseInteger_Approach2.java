package leetcode.math_bits.lc_0007_reverse_integer.java;

// Problem: Reverse Integer
// Approach 2/3: 【Video】Using remainder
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
public class Solution0007_ReverseInteger_Approach2 {
    public int reverse(int x) {
        int res = 0;
        boolean isNegative = x < 0;
        String strX = String.valueOf(Math.abs(x));
        StringBuilder sb = new StringBuilder(strX).reverse();
        
        try {
            res = Integer.parseInt(sb.toString());
        } catch (NumberFormatException e) {
            return 0;
        }
        
        return isNegative ? -res : res;       
    }
}
