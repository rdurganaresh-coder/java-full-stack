package leetcode.dp.lc_3472_longest_palindromic_subsequence_after_at_most_k_operations.java;

// Problem: Longest Palindromic Subsequence After at Most K Operations
// Approach 3/3: Easy to understand || Top Down Approach || Recursion || Memoization || DP || Java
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
public class Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach3 {

    int[][][] dp;
    public int longestPalindromicSubsequence(String s, int k) {
        dp = new int[s.length() + 1][s.length() + 1][k + 1];

        for(int[][] d: dp){
            for(int[] p: d){
                Arrays.fill(p, -1);
            }
        }

        return solve(0, s.length() - 1, k, s);
    }

    public int solve(int i, int j, int k, String s){

        if(i > j){
            return 0;
        }

        if(i == j){
            return 1;
        }

        if(dp[i][j][k] != -1){
            return dp[i][j][k];
        }

        int ans = 0;
        if(s.charAt(i) == s.charAt(j)){
            ans = solve(i + 1, j - 1, k, s) + 2;
        }else{

            ans = Math.max(solve(i + 1, j, k, s), solve(i, j - 1, k, s));

            int diff = getDiff(s.charAt(i), s.charAt(j));
            if(k >= diff){
                ans = Math.max(ans, solve(i + 1, j - 1, k - diff, s) + 2);
            }
        }

        return dp[i][j][k] = ans;
    }

    public int getDiff(char ch1, char ch2){
        int d = Math.abs(ch1 - ch2);
        return Math.min(d, 26 - d);
    }
}
