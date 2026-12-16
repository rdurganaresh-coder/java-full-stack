package leetcode.dp.lc_1312_minimum_insertion_steps_to_make_a_string_palindrome.java;

// Problem: Minimum Insertion Steps to Make a String Palindrome
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/minimum-insertion-steps-to-make-a-string-palindrome/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1312 - Minimum Insertion Steps to Make a String Palindrome (Hard)
 *
 * Given a string s. In one step you can insert any character at any index of the string.
 *
 * Return the minimum number of steps to make s palindrome.
 *
 * A Palindrome String is one that reads the same backward as well as forward.
 *
 * Example 1:
 *
 * Input: s = "zzazz"
 * Output: 0
 * Explanation: The string "zzazz" is already palindrome we do not need any insertions.
 *
 * Example 2:
 *
 * Input: s = "mbadm"
 * Output: 2
 * Explanation: String can be "mbdadbm" or "mdbabdm".
 *
 * Example 3:
 *
 * Input: s = "leetcode"
 * Output: 5
 * Explanation: Inserting 5 characters the string becomes "leetcodocteel".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 500
 *
 * - s consists of lowercase English letters.
 */
public class Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1 {

    private int lcs(String s1, String s2, int m, int n, int[][] memo) {
        if (m == 0 || n == 0) {
            return 0;
        }
        if (memo[m][n] != -1) {
            return memo[m][n];
        }
        if (s1.charAt(m - 1) == s2.charAt(n - 1)) {
            return memo[m][n] = 1 + lcs(s1, s2, m - 1, n - 1, memo);
        }
        return (
            memo[m][n] = Math.max(
                lcs(s1, s2, m - 1, n, memo),
                lcs(s1, s2, m, n - 1, memo)
            )
        );
    }

    public int minInsertions(String s) {
        int n = s.length();
        String sReverse = new StringBuilder(s).reverse().toString();
        int[][] memo = new int[n + 1][n + 1];

        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= n; j++) {
                memo[i][j] = -1;
            }
        }

        return n - lcs(s, sReverse, n, n, memo);
    }
}
