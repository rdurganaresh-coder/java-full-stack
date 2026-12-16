package leetcode.math_bits.lc_0869_reordered_power_of_2.java;

// Problem: Reordered Power of 2
// Approach 2/2: Easy Beginner friendly C++ & Java code with comments | Beats 💯✅ 🔥🚀 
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
public class Solution0869_ReorderedPowerOf2_Approach2 {
    // Count digit frequencies of a non-negative integer n
    private int[] digitFreq(int n) {
        int[] freq = new int[10];
        while (n > 0) {
            freq[n % 10]++;
            n /= 10;
        }
        return freq;
    }

    // Compare two frequency arrays (length 10)
    private boolean equalFreq(int[] a, int[] b) {
        for (int i = 0; i < 10; i++) {
            if (a[i] != b[i])
                return false;
        }
        return true;
    }

    public boolean reorderedPowerOf2(int N) {
        int[] target = digitFreq(N);

        // Check all powers of two up to 2^30 (fits in 32-bit signed int ie till limit ie 10^9)
        for (int i = 0; i <= 30; i++) {
            int powerof2 = (int) Math.pow(2, i); // 2^i
            if (equalFreq(target, digitFreq(powerof2)))
                return true;
        }
        return false;
    }
}
