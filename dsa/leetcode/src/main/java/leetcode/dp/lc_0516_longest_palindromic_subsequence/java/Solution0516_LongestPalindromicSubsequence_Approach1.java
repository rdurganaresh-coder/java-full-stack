package leetcode.dp.lc_0516_longest_palindromic_subsequence.java;

// Problem: Longest Palindromic Subsequence
// Approach 1/2: [Using DP🔥] | Easiest Explanation so far🚀 | Java, C++, Python, JavaScript
// Source: https://leetcode.com/problems/longest-palindromic-subsequence/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #516 - Longest Palindromic Subsequence (Medium)
 *
 * Given a string s, find the longest palindromic subsequence's length in s.
 *
 * A subsequence is a sequence that can be derived from another sequence by deleting some or no elements
 * without changing the order of the remaining elements.
 *
 * Example 1:
 *
 * Input: s = "bbbab"
 * Output: 4
 * Explanation: One possible longest palindromic subsequence is "bbbb".
 *
 * Example 2:
 *
 * Input: s = "cbbd"
 * Output: 2
 * Explanation: One possible longest palindromic subsequence is "bb".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 1000
 *
 * - s consists only of lowercase English letters.
 */
public class Solution0516_LongestPalindromicSubsequence_Approach1 {
    public int longestPalindromeSubseq(String s) {
        // Reverse the original string
        String rev = new StringBuilder(s).reverse().toString();
        
        char[] str1 = s.toCharArray();
        char[] str2 = rev.toCharArray();
        int n = str1.length;

        // DP table for LCS
        int[][] dp = new int[n + 1][n + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (str1[i - 1] == str2[j - 1]) {
                    // Characters match
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    // Mismatch: take max of excluding one char from either string
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[n][n];
    }
}
