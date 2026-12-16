package leetcode.dp.lc_0044_wildcard_matching.java;

// Problem: Wildcard Matching
// Approach 2/2: 🔥 Greedy with Backtracking | Beats 100% ✅ | O(1) Space | Java | C++ | Python | JavaScript | Go 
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
public class Solution0044_WildcardMatching_Approach2 {
    public boolean isMatch(String s, String p) {
        int si = 0, pi = 0, match = 0, star = -1;
        int sn = s.length(), pn = p.length();
        while (si < sn) {
            if (pi < pn && (p.charAt(pi) == '?' || p.charAt(pi) == s.charAt(si))) {
                si++;
                pi++;
            } else if (pi < pn && p.charAt(pi) == '*') {
                star = pi;
                match = si;
                pi++;
            } else if (star != -1) {
                pi = star + 1;
                match++;
                si = match;
            } else {
                return false;
            }
        }
        while (pi < pn && p.charAt(pi) == '*') {
            pi++;
        }
        return pi == pn;
    }
}
