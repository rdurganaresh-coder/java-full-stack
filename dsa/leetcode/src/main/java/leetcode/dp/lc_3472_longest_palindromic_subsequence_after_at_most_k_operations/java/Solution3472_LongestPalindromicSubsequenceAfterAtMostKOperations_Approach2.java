package leetcode.dp.lc_3472_longest_palindromic_subsequence_after_at_most_k_operations.java;

// Problem: Longest Palindromic Subsequence After at Most K Operations
// Approach 2/3: Easy explanation || 3D DP table || simple intuition || recursion | 100% beats
// Source: https://leetcode.com/problems/longest-palindromic-subsequence-after-at-most-k-operations/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3472 - Longest Palindromic Subsequence After at Most K Operations (Medium)
 *
 * You are given a string s and an integer k.
 *
 * In one operation, you can replace the character at any position with the next or previous letter in the
 * alphabet (wrapping around so that 'a' is after 'z'). For example, replacing 'a' with the next letter
 * results in 'b', and replacing 'a' with the previous letter results in 'z'. Similarly, replacing 'z' with
 * the next letter results in 'a', and replacing 'z' with the previous letter results in 'y'.
 *
 * Return the length of the longest palindromic subsequence of s that can be obtained after performing at
 * most k operations.
 *
 * Example 1:
 *
 * Input: s = "abced", k = 2
 *
 * Output: 3
 *
 * Explanation:
 *
 * - Replace s[1] with the next letter, and s becomes "acced".
 *
 * - Replace s[4] with the previous letter, and s becomes "accec".
 *
 * The subsequence "ccc" forms a palindrome of length 3, which is the maximum.
 *
 * Example 2:
 *
 * Input: s = "aaazzz", k = 4
 *
 * Output: 6
 *
 * Explanation:
 *
 * - Replace s[0] with the previous letter, and s becomes "zaazzz".
 *
 * - Replace s[4] with the next letter, and s becomes "zaazaz".
 *
 * - Replace s[3] with the next letter, and s becomes "zaaaaz".
 *
 * The entire string forms a palindrome of length 6.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 200
 *
 * - 1 <= k <= 200
 *
 * - s consists of only lowercase English letters.
 */
public class Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach2 {
    // Function to calculate the cost of changing character 'c' to 'b'
    private int calcost(char c, char b) {
        return Math.min(Math.abs(c - b), 26 - Math.abs(c - b)); // Considering wrap-around distance
    }

    public int longestPalindromicSubsequence(String s, int k) {
        int n = s.length();

        // 3D DP array: dp[i][j][m] stores the longest palindromic subsequence in s[i..j]
        // using at most m modifications.
        int[][][] dp = new int[n][n][k + 1];

        // Base case: A single character is always a palindrome of length 1
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= k; j++) {
                dp[i][i][j] = 1;
            }
        }

        // Base case: Two consecutive characters
        for (int i = 0; i < n - 1; i++) {
            int cost = calcost(s.charAt(i), s.charAt(i + 1));
            for (int j = 0; j <= k; j++) {
                if (j >= cost) 
                    dp[i][i + 1][j] = 2;  // We can make them equal
                else 
                    dp[i][i + 1][j] = 1;  // Otherwise, the best we can do is 1 character as palindrome
            }
        }

        // DP transition: Expanding for substrings of length 3 to n
        for (int len = 3; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int start = i, end = i + len - 1;
                int cost = calcost(s.charAt(start), s.charAt(end));

                for (int j = 0; j <= k; j++) {
                    // If we can make s[start] == s[end], consider two possibilities:
                    // 1. Use `cost` operations to make them equal and take the middle palindrome
                    // 2. Do not modify them and just take the middle palindrome
                    if (j >= cost) {
                        dp[start][end][j] = Math.max(2 + dp[start + 1][end - 1][j - cost], dp[start + 1][end - 1][j]);
                    }

                    // Always maximize with cases where we ignore one of the ends
                    dp[start][end][j] = Math.max(dp[start][end][j], Math.max(dp[start][end - 1][j], dp[start + 1][end][j]));
                }
            }
        }

        return dp[0][n - 1][k];
    }
}
