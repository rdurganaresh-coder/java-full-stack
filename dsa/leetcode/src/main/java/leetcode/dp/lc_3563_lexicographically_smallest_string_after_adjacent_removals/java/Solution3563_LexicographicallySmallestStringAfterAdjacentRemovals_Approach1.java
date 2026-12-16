package leetcode.dp.lc_3563_lexicographically_smallest_string_after_adjacent_removals.java;

// Problem: Lexicographically Smallest String After Adjacent Removals
// Approach 1/3: Short Interval DP With Comments | TC: O(N^3.L) vs O(N^3) Boolean + Suffix DP | Java Py C++ JS Kt
// Source: https://leetcode.com/problems/lexicographically-smallest-string-after-adjacent-removals/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3563 - Lexicographically Smallest String After Adjacent Removals (Hard)
 *
 * You are given a string s consisting of lowercase English letters.
 *
 * You can perform the following operation any number of times (including zero):
 *
 * - Remove any pair of adjacent characters in the string that are consecutive in the alphabet, in either
 * order (e.g., 'a' and 'b', or 'b' and 'a').
 *
 * - Shift the remaining characters to the left to fill the gap.
 *
 * Return the lexicographically smallest string that can be obtained after performing the operations optimally.
 *
 * Note: Consider the alphabet as circular, thus 'a' and 'z' are consecutive.
 *
 * Example 1:
 *
 * Input: s = "abc"
 *
 * Output: "a"
 *
 * Explanation:
 *
 * - Remove "bc" from the string, leaving "a" as the remaining string.
 *
 * - No further operations are possible. Thus, the lexicographically smallest string after all possible
 * removals is "a".
 *
 * Example 2:
 *
 * Input: s = "bcda"
 *
 * Output: ""
 *
 * Explanation:
 *
 * - Remove "cd" from the string, leaving "ba" as the remaining string.
 *
 * - Remove "ba" from the string, leaving "" as the remaining string.
 *
 * - No further operations are possible. Thus, the lexicographically smallest string after all possible
 * removals is "".
 *
 * Example 3:
 *
 * Input: s = "zdce"
 *
 * Output: "zdce"
 *
 * Explanation:
 *
 * - Remove "dc" from the string, leaving "ze" as the remaining string.
 *
 * - No further operations are possible on "ze".
 *
 * - However, since "zdce" is lexicographically smaller than "ze", the smallest string after all possible
 * removals is "zdce".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 250
 *
 * - s consists only of lowercase English letters.
 */
public class Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach1 {
    private boolean isConsec(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;               // circular: 'a' and 'z' are consecutive
    }

    public String lexicographicallySmallestString(String s) {
        int n = s.length();
        String[][] dp = new String[n + 1][n + 1];     // dp[i][j] = smallest result for s[i..j-1]
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= n; j++) {
                dp[i][j] = "";
            }
        }
        for (int len = 1; len <= n; len++) {
            for (int i = 0; i + len <= n; i++) {
                int j = i + len;
                String res = s.charAt(i) + dp[i + 1][j];                 // option 1: keep s[i]
                for (int k = i + 1; k < j; k++) {                        // option 2: pair s[i] with s[k]
                    if (isConsec(s.charAt(i), s.charAt(k)) && dp[i + 1][k].equals("")) {
                        if (dp[k + 1][j].compareTo(res) < 0) {
                            res = dp[k + 1][j];
                        }
                    }
                }
                dp[i][j] = res;
            }
        }
        return dp[0][n];
    }
}
