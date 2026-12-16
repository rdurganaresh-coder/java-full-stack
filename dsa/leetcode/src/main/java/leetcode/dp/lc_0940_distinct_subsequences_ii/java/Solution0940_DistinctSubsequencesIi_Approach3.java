package leetcode.dp.lc_0940_distinct_subsequences_ii.java;

// Problem: Distinct Subsequences II
// Approach 3/3: ᯓ★ Trust me it's not Hard! • O(N) Time & O(1) Space ⚡︎ Visualization • Simple Explanation! ✈︎
// Source: https://leetcode.com/problems/distinct-subsequences-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #940 - Distinct Subsequences II (Hard)
 *
 * Given a string s, return the number of distinct non-empty subsequences of s. Since the answer may be very
 * large, return it modulo 10^9 + 7.
 *
 * A subsequence of a string is a new string that is formed from the original string by deleting some (can
 * be none) of the characters without disturbing the relative positions of the remaining characters. (i.e.,
 * "ace" is a subsequence of "abcde" while "aec" is not.
 *
 * Example 1:
 *
 * Input: s = "abc"
 * Output: 7
 * Explanation: The 7 distinct subsequences are "a", "b", "c", "ab", "ac", "bc", and "abc".
 *
 * Example 2:
 *
 * Input: s = "aba"
 * Output: 6
 * Explanation: The 6 distinct subsequences are "a", "b", "ab", "aa", "ba", and "aba".
 *
 * Example 3:
 *
 * Input: s = "aaa"
 * Output: 3
 * Explanation: The 3 distinct subsequences are "a", "aa" and "aaa".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 2000
 *
 * - s consists of lowercase English letters.
 */
public class Solution0940_DistinctSubsequencesIi_Approach3 {
    public int distinctSubseqII(String s) {
        int n = s.length();
        int MOD = (int) 1e9 + 7;

        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        int result = 0;

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < i; j++) {
                if (s.charAt(i) != s.charAt(j)) {
                    dp[i] = (int) ((dp[i] + (long) dp[j]) % MOD);
                }
            }

            result = (int) ((result + (long) dp[i]) % MOD);
        }

        return result;
    }
}
