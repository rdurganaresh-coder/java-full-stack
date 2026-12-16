package leetcode.dp.lc_0516_longest_palindromic_subsequence.java;

// Problem: Longest Palindromic Subsequence
// Approach 2/2: Direct DP Solution (No Reverse String Needed) | Memoization | C++/Java/Python/C/JS ⭐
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
public class Solution0516_LongestPalindromicSubsequence_Approach2 {
    private int solve(int l, int r, String s, int[][] dp) {
        if (r < l) {
            return 0;
        }

        if (dp[l][r] != -1) {
            return dp[l][r];
        }

        if (s.charAt(l) == s.charAt(r)) {
            if (l == r) {
                return dp[l][r] = 1 + solve(l + 1, r - 1, s, dp);
            }
            return dp[l][r] = 2 + solve(l + 1, r - 1, s, dp);
        }

        return dp[l][r] = Math.max(
            solve(l + 1, r, s, dp),
            solve(l, r - 1, s, dp)
        );
    }

    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }

        return solve(0, n - 1, s, dp);
    }
}
