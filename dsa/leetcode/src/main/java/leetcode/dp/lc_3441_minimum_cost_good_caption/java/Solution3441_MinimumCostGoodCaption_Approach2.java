package leetcode.dp.lc_3441_minimum_cost_good_caption.java;

// Problem: Minimum Cost Good Caption
// Approach 2/3: Recursive DP, Easy To Understand 🚀, Built from Basics, Find minimum cost then generate string.
// Source: https://leetcode.com/problems/minimum-cost-good-caption/

import java.util.*;

import java.util.Arrays;

/**
 * [PROBLEM STATEMENT]
 * #3441 - Minimum Cost Good Caption (Hard)
 *
 * You are given a string caption of length n. A good caption is a string where every character appears in
 * groups of at least 3 consecutive occurrences.
 *
 * For example:
 *
 * - "aaabbb" and "aaaaccc" are good captions.
 *
 * - "aabbb" and "ccccd" are not good captions.
 *
 * You can perform the following operation any number of times:
 *
 * Choose an index i (where 0 <= i < n) and change the character at that index to either:
 *
 * - The character immediately before it in the alphabet (if caption[i] != 'a').
 *
 * - The character immediately after it in the alphabet (if caption[i] != 'z').
 *
 * Your task is to convert the given caption into a good caption using the minimum number of operations, and
 * return it. If there are multiple possible good captions, return the lexicographically smallest one among
 * them. If it is impossible to create a good caption, return an empty string "".
 *
 * Example 1:
 *
 * Input: caption = "cdcd"
 *
 * Output: "cccc"
 *
 * Explanation:
 *
 * It can be shown that the given caption cannot be transformed into a good caption with fewer than 2
 * operations. The possible good captions that can be created using exactly 2 operations are:
 *
 * - "dddd": Change caption[0] and caption[2] to their next character 'd'.
 *
 * - "cccc": Change caption[1] and caption[3] to their previous character 'c'.
 *
 * Since "cccc" is lexicographically smaller than "dddd", return "cccc".
 *
 * Example 2:
 *
 * Input: caption = "aca"
 *
 * Output: "aaa"
 *
 * Explanation:
 *
 * It can be proven that the given caption requires at least 2 operations to be transformed into a good
 * caption. The only good caption that can be obtained with exactly 2 operations is as follows:
 *
 * - Operation 1: Change caption[1] to 'b'. caption = "aba".
 *
 * - Operation 2: Change caption[1] to 'a'. caption = "aaa".
 *
 * Thus, return "aaa".
 *
 * Example 3:
 *
 * Input: caption = "bc"
 *
 * Output: ""
 *
 * Explanation:
 *
 * It can be shown that the given caption cannot be converted to a good caption by using any number of
 * operations.
 *
 * Constraints:
 *
 * - 1 <= caption.length <= 5 * 10^4
 *
 * - caption consists only of lowercase English letters.
 */
public class Solution3441_MinimumCostGoodCaption_Approach2 {
    int[][][] dp = new int[50001][30][5];

    public int f(int i, int cnt, char pre, String str) {
        if (i >= str.length()) {
            if (cnt != 3) {
                return str.length() * 26;
            }
            return 0;
        }
        if (dp[i][pre - 'a'][cnt] != -1) return dp[i][pre - 'a'][cnt];
        int ans = str.length() * 26;
        if (cnt == 3 || i == 0) {
            for (char ch = 'a'; ch <= 'z'; ch++) {
                ans = Math.min(ans, Math.abs(str.charAt(i) - ch) + f(i + 1, ch == pre ? 3 : 1, ch, str));
            }
        } else {
            ans = Math.min(ans, Math.abs(str.charAt(i) - pre) + f(i + 1, cnt + 1, pre, str));
        }
        return dp[i][pre - 'a'][cnt] = ans;
    }

    public void f1(int i, int cnt, char pre, String str, StringBuilder c) {
        if (i >= str.length()) return;
        int ans = str.length() * 26;
        char me = ' ';
        if (cnt == 3 || i == 0) {
            for (char ch = 'a'; ch <= 'z'; ch++) {
                if (Math.abs(str.charAt(i) - ch) + f(i + 1, ch == pre ? 3 : 1, ch, str) < ans) {
                    ans = Math.abs(str.charAt(i) - ch) + f(i + 1, ch == pre ? 3 : 1, ch, str);
                    me = ch;
                }
            }
        } else {
            me = pre;
            ans = Math.min(ans, Math.abs(str.charAt(i) - pre) + f(i + 1, cnt + 1, pre, str));
        }
        c.append(me);
        if (pre != me) {
            f1(i + 1, 1, me, str, c);
        } else {
            f1(i + 1, Math.min(3, cnt + 1), me, str, c);
        }
    }

    public String minCostGoodCaption(String str) {
        int n = str.length();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 30; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }
        if (n < 3) return "";
        f(0, 0, '{', str);
        StringBuilder ans = new StringBuilder();
        f1(0, 0, '{', str, ans);
        return ans.toString();
    }
}
