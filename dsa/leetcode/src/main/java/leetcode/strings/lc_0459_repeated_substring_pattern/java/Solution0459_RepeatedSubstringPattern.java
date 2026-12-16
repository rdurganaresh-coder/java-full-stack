package leetcode.strings.lc_0459_repeated_substring_pattern.java;

// Problem: Repeated Substring Pattern
// Approach 1/1: 【Video】2 solutions
// Source: https://leetcode.com/problems/repeated-substring-pattern/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #459 - Repeated Substring Pattern (Easy)
 *
 * Given a string s, check if it can be constructed by taking a substring of it and appending multiple
 * copies of the substring together.
 *
 * Example 1:
 *
 * Input: s = "abab"
 * Output: true
 * Explanation: It is the substring "ab" twice.
 *
 * Example 2:
 *
 * Input: s = "aba"
 * Output: false
 *
 * Example 3:
 *
 * Input: s = "abcabcabcabc"
 * Output: true
 * Explanation: It is the substring "abc" four times or the substring "abcabc" twice.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^4
 *
 * - s consists of lowercase English letters.
 */
public class Solution0459_RepeatedSubstringPattern {
    public boolean repeatedSubstringPattern(String s) {
        int n = s.length();
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0 && s.substring(0, i).repeat(n / i).equals(s)) {
                return true;
            }
        }
        return false;
    }
}
