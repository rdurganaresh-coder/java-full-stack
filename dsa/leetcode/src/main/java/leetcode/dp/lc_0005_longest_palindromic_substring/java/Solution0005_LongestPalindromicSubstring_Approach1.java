package leetcode.dp.lc_0005_longest_palindromic_substring.java;

// Problem: Longest Palindromic Substring
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/longest-palindromic-substring/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #5 - Longest Palindromic Substring (Medium)
 *
 * Given a string s, return the longest palindromic substring in s.
 *
 * Example 1:
 *
 * Input: s = "babad"
 * Output: "bab"
 * Explanation: "aba" is also a valid answer.
 *
 * Example 2:
 *
 * Input: s = "cbbd"
 * Output: "bb"
 *
 * Constraints:
 *
 * - 1 <= s.length <= 1000
 *
 * - s consist of only digits and English letters.
 */
public class Solution0005_LongestPalindromicSubstring_Approach1 {
    public String longestPalindrome(String s) {
        for (int length = s.length(); length > 0; length--) {
            for (int start = 0; start <= s.length() - length; start++) {
                if (check(start, start + length, s)) {
                    return s.substring(start, start + length);
                }
            }
        }

        return "";
    }

    private boolean check(int i, int j, String s) {
        int left = i;
        int right = j - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}
