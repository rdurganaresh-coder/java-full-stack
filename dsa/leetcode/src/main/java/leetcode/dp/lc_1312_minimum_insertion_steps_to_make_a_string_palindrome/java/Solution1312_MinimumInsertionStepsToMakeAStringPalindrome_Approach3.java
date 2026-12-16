package leetcode.dp.lc_1312_minimum_insertion_steps_to_make_a_string_palindrome.java;

// Problem: Minimum Insertion Steps to Make a String Palindrome
// Approach 3/3: Official Editorial #3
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
public class Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach3 {

    private int lcs(String s1, String s2, int m, int n) {
        int[] dp = new int[n + 1];
        int[] dpPrev = new int[n + 1];

        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                if (i == 0 || j == 0) {
                    // One of the two strings is empty.
                    dp[j] = 0;
                } else if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[j] = 1 + dpPrev[j - 1];
                } else {
                    dp[j] = Math.max(dpPrev[j], dp[j - 1]);
                }
            }
            dpPrev = dp.clone();
        }

        return dp[n];
    }

    public int minInsertions(String s) {
        int n = s.length();
        String sReverse = new StringBuilder(s).reverse().toString();

        return n - lcs(s, sReverse, n, n);
    }
}
