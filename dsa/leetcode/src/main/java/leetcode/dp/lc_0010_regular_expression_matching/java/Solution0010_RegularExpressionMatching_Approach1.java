package leetcode.dp.lc_0010_regular_expression_matching.java;

// Problem: Regular Expression Matching
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/regular-expression-matching/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #10 - Regular Expression Matching (Hard)
 *
 * Given an input string s and a pattern p, implement regular expression matching with support for '.' and
 * '*' where:
 *
 * - '.' Matches any single character.
 *
 * - '*' Matches zero or more of the preceding element.
 *
 * Return a boolean indicating whether the matching covers the entire input string (not partial).
 *
 * Example 1:
 *
 * Input: s = "aa", p = "a"
 * Output: false
 * Explanation: "a" does not match the entire string "aa".
 *
 * Example 2:
 *
 * Input: s = "aa", p = "a*"
 * Output: true
 * Explanation: '*' means zero or more of the preceding element, 'a'. Therefore, by repeating 'a' once, it
 * becomes "aa".
 *
 * Example 3:
 *
 * Input: s = "ab", p = ".*"
 * Output: true
 * Explanation: ".*" means "zero or more (*) of any character (.)".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 20
 *
 * - 1 <= p.length <= 20
 *
 * - s contains only lowercase English letters.
 *
 * - p contains only lowercase English letters, '.', and '*'.
 *
 * - It is guaranteed for each appearance of the character '*', there will be a previous valid character to
 * match.
 */
public class Solution0010_RegularExpressionMatching_Approach1 {
    public boolean isMatch(String text, String pattern) {
        if (pattern.isEmpty()) return text.isEmpty();
        boolean first_match =
            (!text.isEmpty() &&
                (pattern.charAt(0) == text.charAt(0) ||
                    pattern.charAt(0) == '.'));

        if (pattern.length() >= 2 && pattern.charAt(1) == '*') {
            return (
                isMatch(text, pattern.substring(2)) ||
                (first_match && isMatch(text.substring(1), pattern))
            );
        } else {
            return (
                first_match && isMatch(text.substring(1), pattern.substring(1))
            );
        }
    }
}
