package leetcode.math_bits.lc_2842_count_k_subsequences_of_a_string_with_maximum_beauty.java;

// Problem: Count K-Subsequences of a String With Maximum Beauty
// Approach 2/2: Runtime 5 ms Beats 100.00%
// Source: https://leetcode.com/problems/count-k-subsequences-of-a-string-with-maximum-beauty/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2842 - Count K-Subsequences of a String With Maximum Beauty (Hard)
 *
 * You are given a string s and an integer k.
 *
 * A k-subsequence is a subsequence of s, having length k, and all its characters are unique, i.e., every
 * character occurs once.
 *
 * Let f(c) denote the number of times the character c occurs in s.
 *
 * The beauty of a k-subsequence is the sum of f(c) for every character c in the k-subsequence.
 *
 * For example, consider s = "abbbdd" and k = 2:
 *
 * - f('a') = 1, f('b') = 3, f('d') = 2
 *
 * - Some k-subsequences of s are:
 *
 * - "abbbdd" -> "ab" having a beauty of f('a') + f('b') = 4
 *
 * - "abbbdd" -> "ad" having a beauty of f('a') + f('d') = 3
 *
 * - "abbbdd" -> "bd" having a beauty of f('b') + f('d') = 5
 *
 * Return an integer denoting the number of k-subsequences whose beauty is the maximum among all
 * k-subsequences. Since the answer may be too large, return it modulo 10^9 + 7.
 *
 * A subsequence of a string is a new string formed from the original string by deleting some (possibly
 * none) of the characters without disturbing the relative positions of the remaining characters.
 *
 * Notes
 *
 * - f(c) is the number of times a character c occurs in s, not a k-subsequence.
 *
 * - Two k-subsequences are considered different if one is formed by an index that is not present in the
 * other. So, two k-subsequences may form the same string.
 *
 * Example 1:
 *
 * Input: s = "bcca", k = 2
 * Output: 4
 * Explanation: From s we have f('a') = 1, f('b') = 1, and f('c') = 2.
 * The k-subsequences of s are:
 * bcca having a beauty of f('b') + f('c') = 3
 * bcca having a beauty of f('b') + f('c') = 3
 * bcca having a beauty of f('b') + f('a') = 2
 * bcca having a beauty of f('c') + f('a') = 3
 * bcca having a beauty of f('c') + f('a') = 3
 * There are 4 k-subsequences that have the maximum beauty, 3.
 * Hence, the answer is 4.
 *
 * Example 2:
 *
 * Input: s = "abbcd", k = 4
 * Output: 2
 * Explanation: From s we have f('a') = 1, f('b') = 2, f('c') = 1, and f('d') = 1.
 * The k-subsequences of s are:
 * abbcd having a beauty of f('a') + f('b') + f('c') + f('d') = 5
 * abbcd having a beauty of f('a') + f('b') + f('c') + f('d') = 5
 * There are 2 k-subsequences that have the maximum beauty, 5.
 * Hence, the answer is 2.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 2 * 10^5
 *
 * - 1 <= k <= s.length
 *
 * - s consists only of lowercase English letters.
 */
public class Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach2 {
    static final int MOD = 1_000_000_007;

    public int countKSubsequencesWithMaxBeauty(String s, int k) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        // collect non-zero frequencies
        List<Integer> list = new ArrayList<>();
        for (int f : freq) {
            if (f > 0) list.add(f);
        }

        if (list.size() < k) return 0;

        // sort descending
        Collections.sort(list, Collections.reverseOrder());

        long result = 1;

        // multiply top k frequencies
        for (int i = 0; i < k; i++) {
            result = (result * list.get(i)) % MOD;
        }

        int threshold = list.get(k - 1);

        int greater = 0, equal = 0;

        for (int f : list) {
            if (f > threshold) greater++;
            else if (f == threshold) equal++;
        }

        int need = k - greater;

        result = (result * nCr(equal, need)) % MOD;

        return (int) result;
    }

    long nCr(int n, int r) {
        long num = 1, den = 1;

        for (int i = 0; i < r; i++) {
            num = num * (n - i) % MOD;
            den = den * (i + 1) % MOD;
        }

        return num * modInverse(den) % MOD;
    }

    long modInverse(long x) {
        return pow(x, MOD - 2);
    }

    long pow(long a, long b) {
        long res = 1;
        while (b > 0) {
            if ((b & 1) == 1) res = res * a % MOD;
            a = a * a % MOD;
            b >>= 1;
        }
        return res;
    }
}
