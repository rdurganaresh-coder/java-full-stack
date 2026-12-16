package leetcode.math_bits.lc_0372_super_pow.java;

// Problem: Super Pow
// Approach 1/1: A Beginner-Friendly Guide to Euler's Theorem & Binary Exponentiation
// Source: https://leetcode.com/problems/super-pow/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #372 - Super Pow (Medium)
 *
 * Your task is to calculate a^b mod 1337 where a is a positive integer and b is an extremely large positive
 * integer given in the form of an array.
 *
 * Example 1:
 *
 * Input: a = 2, b = [3]
 *
 * Output: 8
 *
 * Explanation:
 *
 * The array b = [3] represents the exponent 3. Therefore, a^3 = 2^3 = 8, so the result is 8.
 *
 * Example 2:
 *
 * Input: a = 2, b = [1,0]
 *
 * Output: 1024
 *
 * Explanation:
 *
 * The array b = [1, 0] represents the exponent 10. Therefore, a^10 = 2^10 = 1024, so the result is 1024.
 *
 * Example 3:
 *
 * Input: a = 1, b = [4,3,3,8,5,2]
 *
 * Output: 1
 *
 * Explanation:
 *
 * The array b = [4, 3, 3, 8, 5, 2] represents a positive exponent. Since a = 1, any positive power of 1 is
 * 1. Therefore, the result is 1.
 *
 * Constraints:
 *
 * - 1 <= a <= 2^31 - 1
 *
 * - 1 <= b.length <= 2000
 *
 * - 0 <= b[i] <= 9
 *
 * - b does not contain leading zeros.
 */
public class Solution0372_SuperPow {

    private int pow(int x, int n, int MOD) {
        int ans = 1;
        x %= MOD;

        while (n > 0) {
            if ((n & 1) == 1) {
                ans = (ans * x) % MOD;
            }

            x = (x * x) % MOD;
            n >>= 1;
        }

        return ans;
    }

    public int superPow(int a, int[] b) {

        if (a == 1) {
            return 1;
        }

        int num = 0;

        for (int val : b) {
            num = (num * 10 + val) % 1140;
        }

        // b is positive, so remainder 0 means
        // the exponent is a positive multiple of 1140.
        if (num == 0) {
            num = 1140;
        }

        return pow(a, num, 1337);
    }
}
