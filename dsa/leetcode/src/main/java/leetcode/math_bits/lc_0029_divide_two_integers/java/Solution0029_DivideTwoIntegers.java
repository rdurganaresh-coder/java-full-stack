package leetcode.math_bits.lc_0029_divide_two_integers.java;

// Problem: Divide Two Integers
// Approach 1/1: ✅Simple 1ms Solution | Learn from Explanation | Java/C++/Python ♥ |
// Source: https://leetcode.com/problems/divide-two-integers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #29 - Divide Two Integers (Medium)
 *
 * Given two integers dividend and divisor, divide two integers without using multiplication, division, and
 * mod operator.
 *
 * The integer division should truncate toward zero, which means losing its fractional part. For example,
 * 8.345 would be truncated to 8, and -2.7335 would be truncated to -2.
 *
 * Return the quotient after dividing dividend by divisor.
 *
 * Note: Assume we are dealing with an environment that could only store integers within the 32-bit signed
 * integer range: [-2^31, 2^31 - 1]. For this problem, if the quotient is strictly greater than 2^31 - 1,
 * then return 2^31 - 1, and if the quotient is strictly less than -2^31, then return -2^31.
 *
 * Example 1:
 *
 * Input: dividend = 10, divisor = 3
 * Output: 3
 * Explanation: 10/3 = 3.33333.. which is truncated to 3.
 *
 * Example 2:
 *
 * Input: dividend = 7, divisor = -3
 * Output: -2
 * Explanation: 7/-3 = -2.33333.. which is truncated to -2.
 *
 * Constraints:
 *
 * - -2^31 <= dividend, divisor <= 2^31 - 1
 *
 * - divisor != 0
 */
public class Solution0029_DivideTwoIntegers {
    public int divide(int dividend, int divisor) {
        if(dividend == divisor) return 1;
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }
        if(divisor == 1) return dividend;
        if(dividend == -1) return -dividend;
        int sign = 1;
        if(dividend>0 && divisor<0) sign = -1;
        if(dividend<0 && divisor>0) sign = -1;

        long n = Math.abs((long)dividend);
        long d = Math.abs((long)divisor);
        int ans = 0;
        while(n>=d)
        {
            int p = 0;
            while(n >= d<<p)
            p++;

            p--;
            n -= d<<p;
            ans += 1<<p;
        }
        if(ans>=Math.pow(2,31) && sign==1) return Integer.MAX_VALUE;
        if(ans>=Math.pow(2,31) && sign==-1) return Integer.MIN_VALUE;

        return ans*sign;
    }
}
