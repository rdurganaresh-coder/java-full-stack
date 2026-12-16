package leetcode.dp.lc_0647_palindromic_substrings.java;

// Problem: Palindromic Substrings
// Approach 2/3: [Beats 96.85%🔥] | Easiest Explanation here🚀 | Java, C++, Python, JavaScript
// Source: https://leetcode.com/problems/palindromic-substrings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #647 - Palindromic Substrings (Medium)
 *
 * Given a string s, return the number of palindromic substrings in it.
 *
 * A string is a palindrome when it reads the same backward as forward.
 *
 * A substring is a contiguous sequence of characters within the string.
 *
 * Example 1:
 *
 * Input: s = "abc"
 * Output: 3
 * Explanation: Three palindromic strings: "a", "b", "c".
 *
 * Example 2:
 *
 * Input: s = "aaa"
 * Output: 6
 * Explanation: Six palindromic strings: "a", "a", "a", "aa", "aa", "aaa".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 1000
 *
 * - s consists of lowercase English letters.
 */
public class Solution0647_PalindromicSubstrings_Approach2 {
    public int countSubstrings(String s) {
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            // Case 1: Odd length palindromes (center is at a character)
            count += expand(s, i, i);
            // Case 2: Even length palindromes (center is between two characters)
            count += expand(s, i, i + 1);
        }
        return count;
    }

    private int expand(String s, int left, int right) {
        int count = 0;
        // Expand outwards as long as characters match and pointers are in bounds
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            count++;
            left--;
            right++;
        }
        return count;
    }
}
