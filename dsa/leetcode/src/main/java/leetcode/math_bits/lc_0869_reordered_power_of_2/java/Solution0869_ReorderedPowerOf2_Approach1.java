package leetcode.math_bits.lc_0869_reordered_power_of_2.java;

// Problem: Reordered Power of 2
// Approach 1/2: Clever trick || Digit Signature Matching || Prime Factorization Hashing
// Source: https://leetcode.com/problems/reordered-power-of-2/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #869 - Reordered Power of 2 (Medium)
 *
 * You are given an integer n. We reorder the digits in any order (including the original order) such that
 * the leading digit is not zero.
 *
 * Return true if and only if we can do this so that the resulting number is a power of two.
 *
 * Example 1:
 *
 * Input: n = 1
 * Output: true
 *
 * Example 2:
 *
 * Input: n = 10
 * Output: false
 *
 * Constraints:
 *
 * - 1 <= n <= 10^9
 */
public class Solution0869_ReorderedPowerOf2_Approach1 {
    public boolean reorderedPowerOf2(int n) {
        String target = sortedString(n);
        for (int i = 0; i < 31; i++) {
            if (sortedString(1 << i).equals(target)) return true;
        }
        return false;
    }

    private String sortedString(int x) {
        char[] arr = String.valueOf(x).toCharArray();
        Arrays.sort(arr);
        return new String(arr);
    }
}
