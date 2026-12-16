package leetcode.math_bits.lc_1830_minimum_number_of_operations_to_make_string_sorted.java;

// Problem: Minimum Number of Operations to Make String Sorted
// Approach 1/1: Inverse of next_permutation | O(n) | Combinatorics | 
// Source: https://leetcode.com/problems/minimum-number-of-operations-to-make-string-sorted/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1830 - Minimum Number of Operations to Make String Sorted (Hard)
 *
 * You are given a string s (0-indexed). You are asked to perform the following operation on s until you get
 * a sorted string:
 *
 * - Find the largest index i such that 1 <= i < s.length and s[i] < s[i - 1].
 *
 * - Find the largest index j such that i <= j < s.length and s[k] < s[i - 1] for all the possible values of
 * k in the range [i, j] inclusive.
 *
 * - Swap the two characters at indices i - 1 and j.
 *
 * - Reverse the suffix starting at index i.
 *
 * Return the number of operations needed to make the string sorted. Since the answer can be too large,
 * return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: s = "cba"
 * Output: 5
 * Explanation: The simulation goes as follows:
 * Operation 1: i=2, j=2. Swap s[1] and s[2] to get s="cab", then reverse the suffix starting at 2. Now, s="cab".
 * Operation 2: i=1, j=2. Swap s[0] and s[2] to get s="bac", then reverse the suffix starting at 1. Now, s="bca".
 * Operation 3: i=2, j=2. Swap s[1] and s[2] to get s="bac", then reverse the suffix starting at 2. Now, s="bac".
 * Operation 4: i=1, j=1. Swap s[0] and s[1] to get s="abc", then reverse the suffix starting at 1. Now, s="acb".
 * Operation 5: i=2, j=2. Swap s[1] and s[2] to get s="abc", then reverse the suffix starting at 2. Now, s="abc".
 *
 * Example 2:
 *
 * Input: s = "aabaa"
 * Output: 2
 * Explanation: The simulation goes as follows:
 * Operation 1: i=3, j=4. Swap s[2] and s[4] to get s="aaaab", then reverse the substring starting at 3.
 * Now, s="aaaba".
 * Operation 2: i=4, j=4. Swap s[3] and s[4] to get s="aaaab", then reverse the substring starting at 4.
 * Now, s="aaaab".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 3000
 *
 * - s consists only of lowercase English letters.
 */
public class Solution1830_MinimumNumberOfOperationsToMakeStringSorted {
    long MOD = 1000000007L;

    public int makeStringSorted(String s) {
        int n = s.length();
        long[] fac = new long[n + 1];
        long[] invFac = new long[n + 1];

        // initialize factorial and inverse factorial arrays
        for (int i = 0; i <= n; i++) {
            fac[i] = 1;
            invFac[i] = 1;
        }
        fillFactorial(fac, invFac, n);

        int[] freq = new int[26];
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        long ans = 0;
        for (int i = 0; i < n; i++) {
            int smallRight = 0;
            for (int j = 0; j < s.charAt(i) - 'a'; j++) {
                smallRight += freq[j] % MOD;
            }

            int rem = n - i - 1;
            long temp = 1;
            temp = (temp * fac[rem]) % MOD;
            temp = (temp * smallRight) % MOD;

            for (int x : freq) {
                if (x > 1) {
                    temp = (temp * invFac[x]) % MOD;
                }
            }

            freq[s.charAt(i) - 'a']--;
            ans = (ans + temp) % MOD;
        }

        return (int) (ans % MOD);
    }

    long modPow(long x, long n) {
        if (x == 1 || n == 0) return 1;
        if (n == 1) return x % MOD;

        if (n % 2 == 1) {
            return (x * modPow((x * x) % MOD, n / 2)) % MOD;
        }
        return modPow((x * x) % MOD, n / 2) % MOD;
    }

    void fillFactorial(long[] fac, long[] invFac, int n) {
        for (int i = 1; i <= n; i++) {
            fac[i] = (fac[i - 1] * i) % MOD;
        }
        invFac[n] = modPow(fac[n], MOD - 2);
        for (int i = n; i >= 1; i--) {
            invFac[i - 1] = (invFac[i] * i) % MOD;
        }
    }
}
