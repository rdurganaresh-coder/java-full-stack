package leetcode.dp.lc_0600_non_negative_integers_without_consecutive_ones.java;

// Problem: Non-negative Integers without Consecutive Ones
// Approach 1/3: Official Editorial #1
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
public class Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach1 {
    public int findIntegers(int num) {
        int count = 0;
        for (int i = 0; i <= num; i++)
            if (check(i))
                count++;
        return count;
    }
    public boolean check(int n) {
        int i = 31;
        while (i > 0) {
            if ((n & (1 << i)) != 0 && (n & (1 << (i - 1))) != 0)
                return false;
            i--;
        }
        return true;
    }
}
