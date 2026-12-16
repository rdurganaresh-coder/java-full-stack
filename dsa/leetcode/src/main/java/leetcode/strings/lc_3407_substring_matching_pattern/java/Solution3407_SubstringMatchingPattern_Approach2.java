package leetcode.strings.lc_3407_substring_matching_pattern.java;

// Problem: Substring Matching Pattern
// Approach 2/3: Python3 || 4 lines, find, rfind  || T/S: 99% / 88%
// Source: https://leetcode.com/problems/substring-matching-pattern/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3407 - Substring Matching Pattern (Easy)
 *
 * You are given a string s and a pattern string p, where p contains exactly one '*' character.
 *
 * The '*' in p can be replaced with any sequence of zero or more characters.
 *
 * Return true if p can be made a substring of s, and false otherwise.
 *
 * Example 1:
 *
 * Input: s = "leetcode", p = "ee*e"
 *
 * Output: true
 *
 * Explanation:
 *
 * By replacing the '*' with "tcod", the substring "eetcode" matches the pattern.
 *
 * Example 2:
 *
 * Input: s = "car", p = "c*v"
 *
 * Output: false
 *
 * Explanation:
 *
 * There is no substring matching the pattern.
 *
 * Example 3:
 *
 * Input: s = "luck", p = "u*"
 *
 * Output: true
 *
 * Explanation:
 *
 * The substrings "u", "uc", and "uck" match the pattern.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 50
 *
 * - 1 <= p.length <= 50
 *
 * - s contains only lowercase English letters.
 *
 * - p contains only lowercase English letters and exactly one '*'
 */
public class Solution3407_SubstringMatchingPattern_Approach2 {
    public boolean hasMatch(String s, String p) {
 
        int starPos = p.indexOf('*');
        String head = p.substring(0, starPos);
        String tail = p.substring(starPos + 1);

        int left = s.indexOf(head);
        int rght = s.lastIndexOf(tail);

        if (left == -1 || rght == -1) return false;
        return left + head.length() <= rght;}
}
