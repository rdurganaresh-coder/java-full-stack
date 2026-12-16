package leetcode.dp.lc_3503_longest_palindrome_after_substring_concatenation_i.java;

// Problem: Longest Palindrome After Substring Concatenation I
// Approach 3/3: Brute Force and easy to understand solution 
// Source: https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3503 - Longest Palindrome After Substring Concatenation I (Medium)
 *
 * You are given two strings, s and t.
 *
 * You can create a new string by selecting a substring from s (possibly empty) and a substring from t
 * (possibly empty), then concatenating them in order.
 *
 * Return the length of the longest palindrome that can be formed this way.
 *
 * Example 1:
 *
 * Input: s = "a", t = "a"
 *
 * Output: 2
 *
 * Explanation:
 *
 * Concatenating "a" from s and "a" from t results in "aa", which is a palindrome of length 2.
 *
 * Example 2:
 *
 * Input: s = "abc", t = "def"
 *
 * Output: 1
 *
 * Explanation:
 *
 * Since all characters are different, the longest palindrome is any single character, so the answer is 1.
 *
 * Example 3:
 *
 * Input: s = "b", t = "aaaa"
 *
 * Output: 4
 *
 * Explanation:
 *
 * Selecting "aaaa" from t is the longest palindrome, so the answer is 4.
 *
 * Example 4:
 *
 * Input: s = "abcde", t = "ecdba"
 *
 * Output: 5
 *
 * Explanation:
 *
 * Concatenating "abc" from s and "ba" from t results in "abcba", which is a palindrome of length 5.
 *
 * Constraints:
 *
 * - 1 <= s.length, t.length <= 30
 *
 * - s and t consist of lowercase English letters.
 */
public class Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach3 {
    public int longestPalindrome(String s, String t) {
        int maxLen = 0;
        int lenS = s.length();
        int lenT = t.length();

        // Iterate over all possible substrings of 's'
        for (int i = 0; i <= lenS; i++) {
            for (int j = i; j <= lenS; j++) {
                String sSub = s.substring(i, j); // Extract substring from 's'
                
                // Iterate over all possible substrings of 't'
                for (int k = 0; k <= lenT; k++) {
                    for (int l = k; l <= lenT; l++) {
                        String tSub = t.substring(k, l); // Extract substring from 't'
                        
                        // Concatenate substrings from 's' and 't'
                        String candidate = sSub + tSub;
                        
                        // Check if the concatenated string is a palindrome
                        if (isPalindrome(candidate)) {
                            maxLen = Math.max(maxLen, candidate.length());
                        }
                    }
                }
            }
        }
        return maxLen; // Return the maximum length of palindrome found
    }
    
    // Helper method to check if a given string is a palindrome
    private boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false; // Not a palindrome if characters don't match
            }
            left++;
            right--;
        }
        return true; // Return true if it is a palindrome
    }
}
