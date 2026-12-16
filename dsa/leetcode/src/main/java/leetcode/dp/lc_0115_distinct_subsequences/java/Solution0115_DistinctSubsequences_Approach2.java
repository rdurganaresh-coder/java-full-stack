package leetcode.dp.lc_0115_distinct_subsequences.java;

// Problem: Distinct Subsequences
// Approach 2/3:  ᯓ★ Trust me it's not Hard! • (Take/NotTake) 1D DP ⚡︎ Visualization • Easy Explanation! ✈︎
// Source: https://leetcode.com/problems/distinct-subsequences/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #115 - Distinct Subsequences (Hard)
 *
 * Given two strings s and t, return the number of distinct subsequences of s which equals t.
 *
 * The test cases are generated so that the answer fits on a 32-bit signed integer.
 *
 * Example 1:
 *
 * Input: s = "rabbbit", t = "rabbit"
 * Output: 3
 * Explanation:
 * As shown below, there are 3 ways you can generate "rabbit" from s.
 * rabbbit
 * rabbbit
 * rabbbit
 *
 * Example 2:
 *
 * Input: s = "babgbag", t = "bag"
 * Output: 5
 * Explanation:
 * As shown below, there are 5 ways you can generate "bag" from s.
 * babgbag
 * babgbag
 * babgbag
 * babgbag
 * babgbag
 *
 * Constraints:
 *
 * - 1 <= s.length, t.length <= 1000
 *
 * - s and t consist of English letters.
 */
public class Solution0115_DistinctSubsequences_Approach2 {
    public int solve(int i, int j, String s, String t, int[][] memo) {
        if (j == t.length())
            return 1;

        if (i == s.length())
            return 0;

        if (memo[i][j] != -1)
            return memo[i][j];

        int notTake = solve(i + 1, j, s, t, memo);
        int take = 0;

        if (s.charAt(i) == t.charAt(j)) {
            take = solve(i + 1, j + 1, s, t, memo);
        }

        return memo[i][j] = take + notTake;
    }

    public int numDistinct(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[][] memo = new int[n][m];
        for (int[] row : memo)
            java.util.Arrays.fill(row, -1);

        return solve(0, 0, s, t, memo);
    }
}
