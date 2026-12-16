package leetcode.dp.lc_0712_minimum_ascii_delete_sum_for_two_strings.java;

// Problem: Minimum ASCII Delete Sum for Two Strings
// Approach 2/3: 【Video】Dynamic Programming
// Source: https://leetcode.com/problems/minimum-ascii-delete-sum-for-two-strings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #712 - Minimum ASCII Delete Sum for Two Strings (Medium)
 *
 * Given two strings s1 and s2, return the lowest ASCII sum of deleted characters to make two strings equal.
 *
 * Example 1:
 *
 * Input: s1 = "sea", s2 = "eat"
 * Output: 231
 * Explanation: Deleting "s" from "sea" adds the ASCII value of "s" (115) to the sum.
 * Deleting "t" from "eat" adds 116 to the sum.
 * At the end, both strings are equal, and 115 + 116 = 231 is the minimum sum possible to achieve this.
 *
 * Example 2:
 *
 * Input: s1 = "delete", s2 = "leet"
 * Output: 403
 * Explanation: Deleting "dee" from "delete" to turn the string into "let",
 * adds 100[d] + 101[e] + 101[e] to the sum.
 * Deleting "e" from "leet" adds 101[e] to the sum.
 * At the end, both strings are equal to "let", and the answer is 100+101+101+101 = 403.
 * If instead we turned both strings into "lee" or "eet", we would get answers of 433 or 417, which are higher.
 *
 * Constraints:
 *
 * - 1 <= s1.length, s2.length <= 1000
 *
 * - s1 and s2 consist of lowercase English letters.
 */
public class Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach2 {
    public int minimumDeleteSum(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        int[] dp = new int[n + 1];

        for (int j = 1; j <= n; j++) {
            dp[j] = dp[j - 1] + s2.charAt(j - 1);
        }

        for (int i = 1; i <= m; i++) {
            int prev = dp[0];
            dp[0] += s1.charAt(i - 1);

            for (int j = 1; j <= n; j++) {
                int temp = dp[j];

                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[j] = prev;
                } else {
                    dp[j] = Math.min(dp[j] + s1.charAt(i - 1), dp[j - 1] + s2.charAt(j - 1));
                }

                prev = temp;
            }
        }

        return dp[n];        
    }
}
