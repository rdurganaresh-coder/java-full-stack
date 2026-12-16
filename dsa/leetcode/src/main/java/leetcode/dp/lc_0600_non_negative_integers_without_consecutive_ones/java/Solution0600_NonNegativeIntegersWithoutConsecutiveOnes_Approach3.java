package leetcode.dp.lc_0600_non_negative_integers_without_consecutive_ones.java;

// Problem: Non-negative Integers without Consecutive Ones
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/non-negative-integers-without-consecutive-ones/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #600 - Non-negative Integers without Consecutive Ones (Hard)
 *
 * Given a positive integer n, return the number of the integers in the range [0, n] whose binary
 * representations do not contain consecutive ones.
 *
 * Example 1:
 *
 * Input: n = 5
 * Output: 5
 * Explanation:
 * Here are the non-negative integers <= 5 with their corresponding binary representations:
 * 0 : 0
 * 1 : 1
 * 2 : 10
 * 3 : 11
 * 4 : 100
 * 5 : 101
 * Among them, only integer 3 disobeys the rule (two consecutive ones) and the other 5 satisfy the rule.
 *
 * Example 2:
 *
 * Input: n = 1
 * Output: 2
 *
 * Example 3:
 *
 * Input: n = 2
 * Output: 3
 *
 * Constraints:
 *
 * - 1 <= n <= 10^9
 */
public class Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach3 {
    public int findIntegers(int num) {
        int[] f = new int[32];
        f[0] = 1;
        f[1] = 2;
        for (int i = 2; i < f.length; i++)
            f[i] = f[i - 1] + f[i - 2];
        int i = 30, sum = 0, prev_bit = 0;
        while (i >= 0) {
            if ((num & (1 << i)) != 0) {
                sum += f[i];
                if (prev_bit == 1) {
                    sum--;
                    break;
                }
                prev_bit = 1;
            } else
                prev_bit = 0;
            i--;
        }
        return sum + 1;
    }
}
