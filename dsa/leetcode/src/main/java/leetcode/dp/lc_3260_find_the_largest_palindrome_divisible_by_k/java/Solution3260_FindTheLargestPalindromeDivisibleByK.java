package leetcode.dp.lc_3260_find_the_largest_palindrome_divisible_by_k.java;

// Problem: Find the Largest Palindrome Divisible by K
// Approach 1/1: 🚀 [Java] Optimal O(N) Greedy Number Theory | 100% Beat Rate
// Source: https://leetcode.com/problems/find-the-largest-palindrome-divisible-by-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3260 - Find the Largest Palindrome Divisible by K (Hard)
 *
 * You are given two positive integers n and k.
 *
 * An integer x is called k-palindromic if:
 *
 * - x is a palindrome.
 *
 * - x is divisible by k.
 *
 * Return the largest integer having n digits (as a string) that is k-palindromic.
 *
 * Note that the integer must not have leading zeros.
 *
 * Example 1:
 *
 * Input: n = 3, k = 5
 *
 * Output: "595"
 *
 * Explanation:
 *
 * 595 is the largest k-palindromic integer with 3 digits.
 *
 * Example 2:
 *
 * Input: n = 1, k = 4
 *
 * Output: "8"
 *
 * Explanation:
 *
 * 4 and 8 are the only k-palindromic integers with 1 digit.
 *
 * Example 3:
 *
 * Input: n = 5, k = 6
 *
 * Output: "89898"
 *
 * Constraints:
 *
 * - 1 <= n <= 10^5
 *
 * - 1 <= k <= 9
 */
public class Solution3260_FindTheLargestPalindromeDivisibleByK {
    public String largestPalindrome(int n, int k) {
        char[] ans = new char[n];
        if (k == 1 || k == 3 || k == 9) { Arrays.fill(ans, '9'); return new String(ans); }
        if (k == 2) { Arrays.fill(ans, '9'); ans[0] = ans[n - 1] = '8'; return new String(ans); }
        if (k == 4) {
            Arrays.fill(ans, '9'); ans[0] = ans[n - 1] = '8';
            if (n >= 2) ans[1] = ans[n - 2] = '8';
            return new String(ans);
        }
        if (k == 5) { Arrays.fill(ans, '9'); ans[0] = ans[n - 1] = '5'; return new String(ans); }
        if (k == 8) {
            Arrays.fill(ans, '9'); int lim = Math.min(3, n);
            for (int i = 0; i < lim; i++) ans[i] = ans[n - 1 - i] = '8';
            return new String(ans);
        }
        if (k == 6) {
            if (n == 1) return "6"; if (n == 2) return "66";
            Arrays.fill(ans, '9'); ans[0] = ans[n - 1] = '8';
            int sum = 16 + 9 * (n - 2);
            if (n % 2 == 1) {
                int mid = n / 2;
                for (int d = 9; d >= 0; d--) if ((sum - 9 + d) % 3 == 0) { ans[mid] = (char) ('0' + d); break; }
            } else {
                int m1 = n / 2 - 1, m2 = n / 2;
                for (int d = 9; d >= 0; d--) if ((sum - 18 + 2 * d) % 3 == 0) { ans[m1] = ans[m2] = (char) ('0' + d); break; }
            }
            return new String(ans);
        }
        Arrays.fill(ans, '9');
        int[] mod7 = new int[n]; mod7[0] = 1;
        for (int i = 1; i < n; i++) mod7[i] = (mod7[i - 1] * 10) % 7;
        int base = 0;
        for (int i = 0; i < n; i++) base = (base + 9 * mod7[i]) % 7;
        if (n % 2 == 1) {
            int mid = n / 2;
            for (int d = 9; d >= 0; d--) if ((base - (9 - d) * mod7[mid]) % 7 == 0) { ans[mid] = (char) ('0' + d); break; }
        } else {
            int m1 = n / 2 - 1, m2 = n / 2, f = (mod7[m1] + mod7[m2]) % 7;
            for (int d = 9; d >= 0; d--) if ((base - (9 - d) * f) % 7 == 0) { ans[m1] = ans[m2] = (char) ('0' + d); break; }
        }
        return new String(ans);
    }
}
