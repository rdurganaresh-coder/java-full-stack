package leetcode.dp.lc_3504_longest_palindrome_after_substring_concatenation_ii.java;

// Problem: Longest Palindrome After Substring Concatenation II
// Approach 1/3: Recursion + Memo || O(n^2) || Pre-compute LCS from ith idx || 3D DP || Well explained || Must check
// Source: https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3504 - Longest Palindrome After Substring Concatenation II (Hard)
 *
 * You are given two strings, s and t.
 *
 * You can create a new string by selecting a substring from s (possibly empty) and a substring from t
 * (possibly empty), then concatenating them in order.
 *
 * Return the length of the longest palindrome that can be formed this way.
 *
 * Example 1:
 *
 * Input: s = "a", t = "a"
 *
 * Output: 2
 *
 * Explanation:
 *
 * Concatenating "a" from s and "a" from t results in "aa", which is a palindrome of length 2.
 *
 * Example 2:
 *
 * Input: s = "abc", t = "def"
 *
 * Output: 1
 *
 * Explanation:
 *
 * Since all characters are different, the longest palindrome is any single character, so the answer is 1.
 *
 * Example 3:
 *
 * Input: s = "b", t = "aaaa"
 *
 * Output: 4
 *
 * Explanation:
 *
 * Selecting "aaaa" from t is the longest palindrome, so the answer is 4.
 *
 * Example 4:
 *
 * Input: s = "abcde", t = "ecdba"
 *
 * Output: 5
 *
 * Explanation:
 *
 * Concatenating "abc" from s and "ba" from t results in "abcba", which is a palindrome of length 5.
 *
 * Constraints:
 *
 * - 1 <= s.length, t.length <= 1000
 *
 * - s and t consist of lowercase English letters.
 */
public class Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach1 {
     static public int longestPalindrome(String s, String t) {
        char[] arr1 = s.toCharArray();
        char[] arr2 = t.toCharArray();
        int n1 = arr1.length, n2 = arr2.length;
        max = 0;

        int[][] dp = new int[n1][n1];
        int[] LCS1 = longestPalindromeSubstring(arr1, dp, n1);

        dp = new int[n2][n2];
        char[] temp = Arrays.copyOf(arr2, n2);

        reverse(temp);
        int[] LCS2 = longestPalindromeSubstring(temp, dp, n2);
        reverse(LCS2);
        
        Integer[][][] dp2 = new Integer[n1][n2][2];
        int ans = solve(0, n2 - 1, 0, arr1, arr2, LCS1, LCS2, dp2);
        return Math.max(ans, max);
    }

    static int max = 0;

    static int solve(int i, int j, int started, char[] arr1, char[] arr2, int[] LCS1, int[] LCS2, Integer[][][] dp) {
        if (i == arr1.length || j < 0) {
            int a = 0;
            if (i < arr1.length) a = LCS1[i];
            if (j >= 0) a = Math.max(a, LCS2[j]);
            return a;
        }
        if (dp[i][j][started] != null) return dp[i][j][started];

        int a = 0, b = 0, c = 0;
        if (started == 0) {
            b = solve(i, j - 1, 0, arr1, arr2, LCS1, LCS2, dp);
            a = solve(i + 1, j, 0, arr1, arr2, LCS1, LCS2, dp);
        }

        if (arr1[i] == arr2[j]) {
            c = 2 + solve(i + 1, j - 1, 1, arr1, arr2, LCS1, LCS2, dp);
        } else {
            c = Math.max(LCS1[i], LCS2[j]);
        }
        return dp[i][j][started] = Math.max(a, Math.max(c, b));
    }

    static int[] longestPalindromeSubstring(char[] arr, int[][] dp, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (arr[i] == arr[j]) dp[i][j] = 1;
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            for (int j = n - 1; j >= 1; j--) {
                if (dp[i][j] == 1) dp[i][j] += dp[i + 1][j - 1];
            }
        }

        int[] LCS1 = new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = i, x = 0; j < n; j++, x++) {
                if (Math.abs(dp[i][j] - dp[i + x][j - x]) == x) {
                    LCS1[i] = Math.max(LCS1[i], x + 1);
                    max = Math.max(max, x + 1);
                }
            }
        }
        return LCS1;
    }

    static void reverse(int[] arr) {
        int i = 0, j = arr.length - 1;
        while (i < j) {
            int swap = arr[i];
            arr[i] = arr[j];
            arr[j] = swap;
            i++;
            j--;
        }
    }

    static void reverse(char[] arr) {
        int i = 0, j = arr.length - 1;
        while (i < j) {
            char swap = arr[i];
            arr[i] = arr[j];
            arr[j] = swap;
            i++;
            j--;
        }
    }
}
