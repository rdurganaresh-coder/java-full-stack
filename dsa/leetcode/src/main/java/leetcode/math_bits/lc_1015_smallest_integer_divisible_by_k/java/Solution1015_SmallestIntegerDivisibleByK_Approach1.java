package leetcode.math_bits.lc_1015_smallest_integer_divisible_by_k.java;

// Problem: Smallest Integer Divisible by K
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/smallest-integer-divisible-by-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1015 - Smallest Integer Divisible by K (Medium)
 *
 * Given a positive integer k, you need to find the length of the smallest positive integer n such that n is
 * divisible by k, and n only contains the digit 1.
 *
 * Return the length of n. If there is no such n, return -1.
 *
 * Note: n may not fit in a 64-bit signed integer.
 *
 * Example 1:
 *
 * Input: k = 1
 * Output: 1
 * Explanation: The smallest answer is n = 1, which has length 1.
 *
 * Example 2:
 *
 * Input: k = 2
 * Output: -1
 * Explanation: There is no such positive integer n divisible by 2.
 *
 * Example 3:
 *
 * Input: k = 3
 * Output: 3
 * Explanation: The smallest answer is n = 111, which has length 3.
 *
 * Constraints:
 *
 * - 1 <= k <= 10^5
 */
public class Solution1015_SmallestIntegerDivisibleByK_Approach1 {
    public int smallestRepunitDivByK(int K) {
        int remainder = 0;
        for (int length_N = 1; length_N <= K; length_N++) {
            remainder = (remainder * 10 + 1) % K;
            if (remainder == 0) {
                return length_N;
            }
        }
        return -1;
    }
}
