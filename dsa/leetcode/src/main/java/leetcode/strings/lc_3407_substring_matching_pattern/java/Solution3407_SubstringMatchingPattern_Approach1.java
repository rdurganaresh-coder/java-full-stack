package leetcode.strings.lc_3407_substring_matching_pattern.java;

// Problem: Substring Matching Pattern
// Approach 1/3: Simple Java Solution Beats 100% 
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
public class Solution3407_SubstringMatchingPattern_Approach1 {
    public boolean hasMatch(String s, String p) {
        int index = p.indexOf('*');
        int firstpos = s.indexOf(p.substring(0, index)); 
// finding if the pre * pattern is present in the word , if not its -1
        int secondpos = s.indexOf(p.substring(index + 1), firstpos + index); 
// finding if the post * pattern is present in the word , if not its -1
        if (firstpos != -1 && secondpos != -1) {
// comparing if both the firstpos and secondpos are not -1 , if not then it means both patterns are present in the word
            return true;
        }
        return false;
    }
}
