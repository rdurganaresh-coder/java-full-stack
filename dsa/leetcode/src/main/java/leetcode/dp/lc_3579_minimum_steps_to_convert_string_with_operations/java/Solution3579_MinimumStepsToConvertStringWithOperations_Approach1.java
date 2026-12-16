package leetcode.dp.lc_3579_minimum_steps_to_convert_string_with_operations.java;

// Problem: Minimum Steps to Convert String with Operations
// Approach 1/3: 100% beat || 2D DP || Recursion + Memo || DP + Greedy || O(n^3)
// Source: https://leetcode.com/problems/minimum-steps-to-convert-string-with-operations/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3579 - Minimum Steps to Convert String with Operations (Hard)
 *
 * You are given two strings, word1 and word2, of equal length. You need to transform word1 into word2.
 *
 * For this, divide word1 into one or more contiguous substrings. For each substring substr you can perform
 * the following operations:
 *
 * -
 *
 * Replace: Replace the character at any one index of substr with another lowercase English letter.
 *
 * -
 *
 * Swap: Swap any two characters in substr.
 *
 * -
 *
 * Reverse Substring: Reverse substr.
 *
 * Each of these counts as one operation and each character of each substring can be used in each type of
 * operation at most once (i.e. no single index may be involved in more than one replace, one swap, or one
 * reverse).
 *
 * Return the minimum number of operations required to transform word1 into word2.
 *
 * Example 1:
 *
 * Input: word1 = "abcdf", word2 = "dacbe"
 *
 * Output: 4
 *
 * Explanation:
 *
 * Divide word1 into "ab", "c", and "df". The operations are:
 *
 * - For the substring "ab",
 *
 * - Perform operation of type 3 on "ab" -> "ba".
 *
 * - Perform operation of type 1 on "ba" -> "da".
 *
 * - For the substring "c" do no operations.
 *
 * - For the substring "df",
 *
 * - Perform operation of type 1 on "df" -> "bf".
 *
 * - Perform operation of type 1 on "bf" -> "be".
 *
 * Example 2:
 *
 * Input: word1 = "abceded", word2 = "baecfef"
 *
 * Output: 4
 *
 * Explanation:
 *
 * Divide word1 into "ab", "ce", and "ded". The operations are:
 *
 * - For the substring "ab",
 *
 * - Perform operation of type 2 on "ab" -> "ba".
 *
 * - For the substring "ce",
 *
 * - Perform operation of type 2 on "ce" -> "ec".
 *
 * - For the substring "ded",
 *
 * - Perform operation of type 1 on "ded" -> "fed".
 *
 * - Perform operation of type 1 on "fed" -> "fef".
 *
 * Example 3:
 *
 * Input: word1 = "abcdef", word2 = "fedabc"
 *
 * Output: 2
 *
 * Explanation:
 *
 * Divide word1 into "abcdef". The operations are:
 *
 * - For the substring "abcdef",
 *
 * - Perform operation of type 3 on "abcdef" -> "fedcba".
 *
 * - Perform operation of type 2 on "fedcba" -> "fedabc".
 *
 * Constraints:
 *
 * - 1 <= word1.length == word2.length <= 100
 *
 * - word1 and word2 consist only of lowercase English letters.
 */
public class Solution3579_MinimumStepsToConvertStringWithOperations_Approach1 {
    static public int minOperations(String word1, String word2) {
        char[] arr1 = word1.toCharArray();
        char[] arr2 = word2.toCharArray();
        int n = arr1.length;
        Integer[][] dp = new Integer[n][n];
        int ans = solve(0, 0, arr1, arr2, n, dp);
        return ans;
    }

    static int solve(int i, int j, char[] arr1, char[] arr2, int n, Integer[][] dp) {
        if (i >= n) return 0;
        if (j >= n) return 100000;

        if (dp[i][j] != null) return dp[i][j];

        int startSubstr = 0, dontStartSubstr = 0;
        dontStartSubstr = solve(i, j + 1, arr1, arr2, n, dp);
        startSubstr = Math.min(mininumOpr(arr1, arr2, i, j, false), mininumOpr(arr1, arr2, i, j, true)) + solve(j + 1, j + 1, arr1, arr2, n, dp);
        return dp[i][j] = Math.min(startSubstr, dontStartSubstr);
    }

    static int mininumOpr(char[] arr1, char[] arr2, int i, int j, boolean isReversed) {
        int operations = (isReversed ? 1 : 0), x = i, y = 0, n = arr1.length, idx = (isReversed ? j : i), mul = (isReversed ? -1 : 1);
        int[][] freqOfMismatched = new int[26][26];
        for (int k = i; k <= j; k++) {
            if (arr1[x] != arr2[idx]) {
                char wanted = arr1[x], got = arr2[idx];
                if (freqOfMismatched[got - 'a'][wanted - 'a'] > 0) {
                    freqOfMismatched[got - 'a'][wanted - 'a']--;
                } else {
                    freqOfMismatched[wanted - 'a'][got - 'a']++;
                    operations++;
                }
            }
            x++;
            idx = idx + 1 * mul;
        }
        return operations;
    }

}
