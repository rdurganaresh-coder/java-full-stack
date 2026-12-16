package leetcode.dp.lc_0730_count_different_palindromic_subsequences.java;

// Problem: Count Different Palindromic Subsequences
// Approach 2/2: Java 2D DP Intuitive Solution | 53ms solution
// Source: https://leetcode.com/problems/count-different-palindromic-subsequences/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #730 - Count Different Palindromic Subsequences (Hard)
 *
 * Given a string s, return the number of different non-empty palindromic subsequences in s. Since the
 * answer may be very large, return it modulo 10^9 + 7.
 *
 * A subsequence of a string is obtained by deleting zero or more characters from the string.
 *
 * A sequence is palindromic if it is equal to the sequence reversed.
 *
 * Two sequences a_1, a_2, ... and b_1, b_2, ... are different if there is some i for which a_i != b_i.
 *
 * Example 1:
 *
 * Input: s = "bccb"
 * Output: 6
 * Explanation: The 6 different non-empty palindromic subsequences are 'b', 'c', 'bb', 'cc', 'bcb', 'bccb'.
 * Note that 'bcb' is counted only once, even though it occurs twice.
 *
 * Example 2:
 *
 * Input: s = "abcdabcdabcdabcdabcdabcdabcdabcddcbadcbadcbadcbadcbadcbadcbadcba"
 * Output: 104860361
 * Explanation: There are 3104860382 different non-empty palindromic subsequences, which is 104860361 modulo
 * 10^9 + 7.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 1000
 *
 * - s[i] is either 'a', 'b', 'c', or 'd'.
 */
public class Solution0730_CountDifferentPalindromicSubsequences_Approach2 {
    public int countPalindromicSubsequences(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];
        int MOD = 1000000007;

        for (int i = 0; i < n; i++) dp[i][i] = 1;

        for (int len = 2; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;
                if (s.charAt(i) != s.charAt(j)) {
                    dp[i][j] = (dp[i+1][j] + dp[i][j-1] - dp[i+1][j-1]) % MOD;
                } else {
                    int l = i + 1, r = j - 1;
                    while (l <= r && s.charAt(l) != s.charAt(i)) l++;
                    while (l <= r && s.charAt(r) != s.charAt(j)) r--;

                    if (l > r) { 
                        dp[i][j] = (2 * dp[i+1][j-1] + 2) % MOD;
                    } else if (l == r) { 
                        dp[i][j] = (2 * dp[i+1][j-1] + 1) % MOD;
                    } else { 
                        dp[i][j] = (2 * dp[i+1][j-1] - dp[l+1][r-1]) % MOD;
                    }
                }
                if (dp[i][j] < 0) dp[i][j] += MOD;
            }
        }

        return dp[0][n-1];
    }
}
