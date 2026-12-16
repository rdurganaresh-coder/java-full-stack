package leetcode.dp.lc_0044_wildcard_matching.java;

// Problem: Wildcard Matching
// Approach 1/2: ✅Easy and Optimal || 4 Approaches : Recursive || Memoization || Tabulation || Space Optimization
// Source: https://leetcode.com/problems/wildcard-matching/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #44 - Wildcard Matching (Hard)
 *
 * Given an input string (s) and a pattern (p), implement wildcard pattern matching with support for '?' and
 * '*' where:
 *
 * - '?' Matches any single character.
 *
 * - '*' Matches any sequence of characters (including the empty sequence).
 *
 * The matching should cover the entire input string (not partial).
 *
 * Example 1:
 *
 * Input: s = "aa", p = "a"
 * Output: false
 * Explanation: "a" does not match the entire string "aa".
 *
 * Example 2:
 *
 * Input: s = "aa", p = "*"
 * Output: true
 * Explanation: '*' matches any sequence.
 *
 * Example 3:
 *
 * Input: s = "cb", p = "?a"
 * Output: false
 * Explanation: '?' matches 'c', but the second letter is 'a', which does not match 'b'.
 *
 * Constraints:
 *
 * - 0 <= s.length, p.length <= 2000
 *
 * - s contains only lowercase English letters.
 *
 * - p contains only lowercase English letters, '?' or '*'.
 */
public class Solution0044_WildcardMatching_Approach1 {
    public boolean solve(int index1, int index2, String text, String pattern) {
        if (index1 < 0 && index2 < 0) return true;
        if (index2 < 0 && index1 >= 0) return false;
        if (index1 < 0 && index2 >= 0) {
            for (int i = 0; i <= index2; i++) {
                if (pattern.charAt(i) != '*') return false;
            }
            return true;
        }

        if (text.charAt(index1) == pattern.charAt(index2) || pattern.charAt(index2) == '?') {
            return solve(index1 - 1, index2 - 1, text, pattern);
        }

        if (pattern.charAt(index2) == '*') {
            return solve(index1 - 1, index2, text, pattern) || solve(index1, index2 - 1, text, pattern);
        }

        return false;
    }

    public boolean isMatch(String s, String p) {
        int n1 = s.length();
        int n2 = p.length();
        return solve(n1 - 1, n2 - 1, s, p);
    }
}
