package leetcode.dp.lc_0583_delete_operation_for_two_strings.java;

// Problem: Delete Operation for Two Strings
// Approach 1/2: [Beats 98.39%🔥] | Beginner Friendly Explanation🚀 | Java, C++, Python, JavaScript
// Source: https://leetcode.com/problems/delete-operation-for-two-strings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #583 - Delete Operation for Two Strings (Medium)
 *
 * Given two strings word1 and word2, return the minimum number of steps required to make word1 and word2
 * the same.
 *
 * In one step, you can delete exactly one character in either string.
 *
 * Example 1:
 *
 * Input: word1 = "sea", word2 = "eat"
 * Output: 2
 * Explanation: You need one step to make "sea" to "ea" and another step to make "eat" to "ea".
 *
 * Example 2:
 *
 * Input: word1 = "leetcode", word2 = "etco"
 * Output: 4
 *
 * Constraints:
 *
 * - 1 <= word1.length, word2.length <= 500
 *
 * - word1 and word2 consist of only lowercase English letters.
 */
public class Solution0583_DeleteOperationForTwoStrings_Approach1 {
    public int minDistance(String word1, String word2) {
        char[] str1 = word1.toCharArray();
        char[] str2 = word2.toCharArray();
        int n = str1.length;
        int m = str2.length;

        int[][] dp = new int[n + 1][m + 1];

        // Standard LCS DP approach
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (str1[i - 1] == str2[j - 1]) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        
        // Final Formula: n + m - 2 * LCS
        return n + m - 2 * dp[n][m];
    }
}
