package leetcode.math_bits.lc_2843_count_symmetric_integers.java;

// Problem: Count Symmetric Integers
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/count-symmetric-integers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2843 - Count Symmetric Integers (Easy)
 *
 * You are given two positive integers low and high.
 *
 * An integer x consisting of 2 * n digits is symmetric if the sum of the first n digits of x is equal to
 * the sum of the last n digits of x. Numbers with an odd number of digits are never symmetric.
 *
 * Return the number of symmetric integers in the range [low, high].
 *
 * Example 1:
 *
 * Input: low = 1, high = 100
 * Output: 9
 * Explanation: There are 9 symmetric integers between 1 and 100: 11, 22, 33, 44, 55, 66, 77, 88, and 99.
 *
 * Example 2:
 *
 * Input: low = 1200, high = 1230
 * Output: 4
 * Explanation: There are 4 symmetric integers between 1200 and 1230: 1203, 1212, 1221, and 1230.
 *
 * Constraints:
 *
 * - 1 <= low <= high <= 10^4
 */
public class Solution2843_CountSymmetricIntegers_Approach1 {

    public int countSymmetricIntegers(int low, int high) {
        int res = 0;
        for (int a = low; a <= high; ++a) {
            if (a < 100 && a % 11 == 0) {
                res++;
            } else if (1000 <= a && a < 10000) {
                int left = a / 1000 + (a % 1000) / 100;
                int right = (a % 100) / 10 + (a % 10);
                if (left == right) {
                    res++;
                }
            }
        }
        return res;
    }
}
