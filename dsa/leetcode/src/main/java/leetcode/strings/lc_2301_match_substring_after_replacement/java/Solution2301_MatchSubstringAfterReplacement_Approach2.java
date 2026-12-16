package leetcode.strings.lc_2301_match_substring_after_replacement.java;

// Problem: Match Substring After Replacement
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/match-substring-after-replacement/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2301 - Match Substring After Replacement (Hard)
 *
 * You are given two strings s and sub. You are also given a 2D character array mappings where mappings[i] =
 * [old_i, new_i] indicates that you may perform the following operation any number of times:
 *
 * - Replace a character old_i of sub with new_i.
 *
 * Each character in sub cannot be replaced more than once.
 *
 * Return true if it is possible to make sub a substring of s by replacing zero or more characters according
 * to mappings. Otherwise, return false.
 *
 * A substring is a contiguous non-empty sequence of characters within a string.
 *
 * Example 1:
 *
 * Input: s = "fool3e7bar", sub = "leet", mappings = [["e","3"],["t","7"],["t","8"]]
 * Output: true
 * Explanation: Replace the first 'e' in sub with '3' and 't' in sub with '7'.
 * Now sub = "l3e7" is a substring of s, so we return true.
 *
 * Example 2:
 *
 * Input: s = "fooleetbar", sub = "f00l", mappings = [["o","0"]]
 * Output: false
 * Explanation: The string "f00l" is not a substring of s and no replacements can be made.
 * Note that we cannot replace '0' with 'o'.
 *
 * Example 3:
 *
 * Input: s = "Fool33tbaR", sub = "leetd", mappings = [["e","3"],["t","7"],["t","8"],["d","b"],["p","b"]]
 * Output: true
 * Explanation: Replace the first and second 'e' in sub with '3' and 'd' in sub with 'b'.
 * Now sub = "l33tb" is a substring of s, so we return true.
 *
 * Constraints:
 *
 * - 1 <= sub.length <= s.length <= 5000
 *
 * - 0 <= mappings.length <= 1000
 *
 * - mappings[i].length == 2
 *
 * - old_i != new_i
 *
 * - s and sub consist of uppercase and lowercase English letters and digits.
 *
 * - old_i and new_i are either uppercase or lowercase English letters or digits.
 */
public class Solution2301_MatchSubstringAfterReplacement_Approach2 {

    private static int id(char c) {
        if ('0' <= c && c <= '9') {
            return c - '0';
        }
        if ('A' <= c && c <= 'Z') {
            return c - 'A' + 10;
        }
        return c - 'a' + 36;
    }

    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        long[] allowed = new long[62];
        for (int i = 0; i < 62; i++) {
            allowed[i] = 1L << i;
        }
        for (char[] p : mappings) {
            allowed[id(p[0])] |= 1L << id(p[1]);
        }
        for (int i = 0; i < n - m + 1; i++) {
            for (int j = 0; j < m; j++) {
                if (
                    (allowed[id(sub.charAt(j))] &
                        (1L << id(s.charAt(i + j)))) ==
                    0
                ) {
                    break;
                }
                if (j == m - 1) {
                    return true;
                }
            }
        }
        return false;
    }
}
