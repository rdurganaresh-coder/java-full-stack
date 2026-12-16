package leetcode.dp.lc_3504_longest_palindrome_after_substring_concatenation_ii.java;

// Problem: Longest Palindrome After Substring Concatenation II
// Approach 2/3: DP optimal solution 112 ms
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
public class Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach2 {
    public int longestPalindrome(String s, String t) {
        String tReversed = new StringBuilder(t).reverse().toString();

        List<int[]> sameSections = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            int k = i;
            for (int j = 0; j < tReversed.length(); j++) {
                if (k < s.length() && tReversed.charAt(j) == s.charAt(k)) k++;
                else {
                    if (k > i) sameSections.add(new int[]{i, j - (k - i), k - i});
                    k = i;
                    if (tReversed.charAt(j) == s.charAt(k)) k++;
                }
            }
            if (k > i) sameSections.add(new int[]{i, tReversed.length() - (k - i), k - i});
        }

        boolean[][] dpS = new boolean[s.length()][s.length()];
        boolean[][] dpT = new boolean[tReversed.length()][tReversed.length()];
        fillPalindromeDp(dpS, s);
        fillPalindromeDp(dpT, tReversed);
        int[] longestPalS = new int[s.length()];
        int[] longestPalT = new int[tReversed.length()];

        for (int i = 0; i < dpS.length; i++) {
            if (dpS[i][dpS.length - 1]) longestPalS[i] = dpS.length - i;
            else {
                for (int j = i; j < dpS.length; j++) {
                    if (dpS[i][j]) {
                        longestPalS[i] = j - i + 1;
                    }
                }
            }
        }

        for (int i = 0; i < dpT.length; i++) {
            if (dpT[i][dpT.length - 1]) longestPalT[i] = dpT.length - i;
            else {
                for (int j = i; j < dpT.length; j++) {
                    if (dpT[i][j]) {
                        longestPalT[i] = j - i + 1;
                    }
                }
            }
        }

        int ans = 0;
        for (int[] section : sameSections) {
            int start1 = section[0];
            int start2 = section[1];
            int len = section[2];

            int lenPalAfterS = start1 + len >= longestPalS.length ? 0 : longestPalS[start1 + len];
            int lenPalAfterT = start2 + len >= longestPalT.length ? 0 : longestPalT[start2 + len];

            ans = Math.max(ans, Math.max(lenPalAfterS, lenPalAfterT) + len * 2);
        }

        for (int i = 0; i < longestPalS.length; i++) ans = Math.max(ans, longestPalS[i]);
        for (int i = 0; i < longestPalT.length; i++) ans = Math.max(ans, longestPalT[i]);

        return ans;
    }

    void fillPalindromeDp(boolean[][] dp, String s) {
        for (int i = 0; i < s.length(); i++) dp[i][i] = true;
        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) == s.charAt(i + 1)) dp[i][i + 1] = true;
        }

        for (int diff = 2; diff < s.length(); diff++) {
            for (int i = 0; i + diff < s.length(); i++) {
                if (s.charAt(i) == s.charAt(i + diff) && dp[i + 1][i + diff - 1]) {
                    dp[i][i + diff] = true;
                }
            }
        }
    }
}
