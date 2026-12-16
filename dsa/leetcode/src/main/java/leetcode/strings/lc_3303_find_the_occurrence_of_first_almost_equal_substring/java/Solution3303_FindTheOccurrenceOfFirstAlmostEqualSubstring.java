package leetcode.strings.lc_3303_find_the_occurrence_of_first_almost_equal_substring.java;

// Problem: Find the Occurrence of First Almost Equal Substring
// Approach 1/1: 🚀 [C++/Python/Java] Clean O(N + M) Bidirectional Z-Algorithm | 100% Deterministic ⚡
// Source: https://leetcode.com/problems/find-the-occurrence-of-first-almost-equal-substring/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3303 - Find the Occurrence of First Almost Equal Substring (Hard)
 *
 * You are given two strings s and pattern.
 *
 * A string x is called almost equal to y if you can change at most one character in x to make it identical to y.
 *
 * Return the smallest starting index of a substring in s that is almost equal to pattern. If no such index
 * exists, return -1.
 *
 * A substring is a contiguous non-empty sequence of characters within a string.
 *
 * Example 1:
 *
 * Input: s = "abcdefg", pattern = "bcdffg"
 *
 * Output: 1
 *
 * Explanation:
 *
 * The substring s[1..6] == "bcdefg" can be converted to "bcdffg" by changing s[4] to "f".
 *
 * Example 2:
 *
 * Input: s = "ababbababa", pattern = "bacaba"
 *
 * Output: 4
 *
 * Explanation:
 *
 * The substring s[4..9] == "bababa" can be converted to "bacaba" by changing s[6] to "c".
 *
 * Example 3:
 *
 * Input: s = "abcd", pattern = "dba"
 *
 * Output: -1
 *
 * Example 4:
 *
 * Input: s = "dde", pattern = "d"
 *
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= pattern.length < s.length <= 10^5
 *
 * - s and pattern consist only of lowercase English letters.
 *
 * Follow-up: Could you solve the problem if at most k consecutive characters can be changed?
 */
public class Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring {
    private int[] computeZ(String s) {
        int n = s.length(), l = 0, r = 0;
        int[] z = new int[n];
        for (int i = 1; i < n; i++) {
            if (i <= r) z[i] = Math.min(r - i + 1, z[i - l]);
            while (i + z[i] < n && s.charAt(z[i]) == s.charAt(i + z[i])) z[i]++;
            if (i + z[i] - 1 > r) { l = i; r = i + z[i] - 1; }
        }
        return z;
    }

    public int minStartingIndex(String s, String pattern) {
        int n = s.length(), m = pattern.length();
        if (m > n) return -1;

        int[] z1 = computeZ(pattern + "#" + s);
        int[] z2 = computeZ(new StringBuilder(pattern).reverse().toString() + "#" + new StringBuilder(s).reverse().toString());

        for (int i = 0; i <= n - m; i++) {
            int lcp = Math.min(z1[m + 1 + i], m);
            int lcs = Math.min(z2[m + 1 + (n - m - i)], m);
            if (lcp + lcs >= m - 1) return i;
        }
        return -1;
    }
}
