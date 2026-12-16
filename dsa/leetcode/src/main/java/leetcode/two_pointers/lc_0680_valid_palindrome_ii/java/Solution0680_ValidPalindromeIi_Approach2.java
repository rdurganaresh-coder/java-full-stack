package leetcode.two_pointers.lc_0680_valid_palindrome_ii.java;

// Problem: Valid Palindrome II
// Approach 2/3: Beats 100%✅| Two-Pointer Approach🚀| JAVA/C++/Python/JS/Go | Easy & Beginner's Friendly Solution
// Source: https://leetcode.com/problems/valid-palindrome-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #680 - Valid Palindrome II (Easy)
 *
 * Given a string s, return true if the s can be palindrome after deleting at most one character from it.
 *
 * Example 1:
 *
 * Input: s = "aba"
 * Output: true
 *
 * Example 2:
 *
 * Input: s = "abca"
 * Output: true
 * Explanation: You could delete the character 'c'.
 *
 * Example 3:
 *
 * Input: s = "abc"
 * Output: false
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists of lowercase English letters.
 */
public class Solution0680_ValidPalindromeIi_Approach2 {
    public boolean validPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) == s.charAt(right)) {
                left++;
                right--;
            } else {
                return isPalindrome(s, left + 1, right) || isPalindrome(s, left, right - 1);
            }
        }
        return true;
    }  
    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) return false;
        }
        return true;
    }
}
