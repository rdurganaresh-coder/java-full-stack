package leetcode.dp.lc_0940_distinct_subsequences_ii.java;

// Problem: Distinct Subsequences II
// Approach 2/3:  Character DP | Duplicate Tracking | No Extra Space | Beats 100%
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
public class Solution0940_DistinctSubsequencesIi_Approach2 {
    static constexpr int MOD = 1e9 + 7;

public:
    int distinctSubseqII(string s) {
        int tot = 0, dp[26]{};

        for (auto& c : s) {
            c -= 'a';
            int add = (tot - dp[c] + MOD) % MOD;
            dp[c] = 1 + tot;
            tot = (dp[c] + add) % MOD;
        }

        return tot;
    }
};
