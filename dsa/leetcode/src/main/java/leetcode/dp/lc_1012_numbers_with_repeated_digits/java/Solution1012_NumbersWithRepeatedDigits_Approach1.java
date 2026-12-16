package leetcode.dp.lc_1012_numbers_with_repeated_digits.java;

// Problem: Numbers With Repeated Digits
// Approach 1/2: 👍 Combinatorial more optimal than DP 👍
// Source: https://leetcode.com/problems/numbers-with-repeated-digits/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1012 - Numbers With Repeated Digits (Hard)
 *
 * Given an integer n, return the number of positive integers in the range [1, n] that have at least one
 * repeated digit.
 *
 * Example 1:
 *
 * Input: n = 20
 * Output: 1
 * Explanation: The only positive number (<= 20) with at least 1 repeated digit is 11.
 *
 * Example 2:
 *
 * Input: n = 100
 * Output: 10
 * Explanation: The positive numbers (<= 100) with atleast 1 repeated digit are 11, 22, 33, 44, 55, 66, 77,
 * 88, 99, and 100.
 *
 * Example 3:
 *
 * Input: n = 1000
 * Output: 262
 *
 * Constraints:
 *
 * - 1 <= n <= 10^9
 */
public class Solution1012_NumbersWithRepeatedDigits_Approach1 {
    public int numDupDigitsAtMostN(int n) {
        String s = Integer.toString(n);
        int k = s.length();
        
        // permutations helper
        final java.util.function.BiFunction<Integer,Integer,Integer> perm = (m, r) -> {
            int res = 1;
            for (int i = 0; i < r; i++) res *= (m - i);
            return res;
        };
        
        int countUnique = 0;
        for (int len = 1; len < k; len++) {
            countUnique += 9 * perm.apply(9, len - 1);
        }
        boolean[] seen = new boolean[10];
        boolean duplicate = false;
        for (int i = 0; i < k; i++) {
            int d = s.charAt(i) - '0';
            for (int x = (i == 0 ? 1 : 0); x < d; x++) {
                if (!seen[x]) {
                    countUnique += perm.apply(9 - i, k - i - 1);
                }
            }
            if (seen[d]) {
                duplicate = true;
                break;
            }
            seen[d] = true;
        }
        if (!duplicate) countUnique++;
        return n - countUnique;
    }
}
