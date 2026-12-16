package leetcode.dp.lc_1397_find_all_good_strings.java;

// Problem: Find All Good Strings
// Approach 2/2: KMP + DFS + Memoization (DP) solution in Java
// Source: https://leetcode.com/problems/find-all-good-strings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1397 - Find All Good Strings (Hard)
 *
 * Given the strings s1 and s2 of size n and the string evil, return the number of good strings.
 *
 * A good string has size n, it is alphabetically greater than or equal to s1, it is alphabetically smaller
 * than or equal to s2, and it does not contain the string evil as a substring. Since the answer can be a
 * huge number, return this modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: n = 2, s1 = "aa", s2 = "da", evil = "b"
 * Output: 51
 * Explanation: There are 25 good strings starting with 'a': "aa","ac","ad",...,"az". Then there are 25 good
 * strings starting with 'c': "ca","cc","cd",...,"cz" and finally there is one good string starting with
 * 'd': "da".
 *
 * Example 2:
 *
 * Input: n = 8, s1 = "leetcode", s2 = "leetgoes", evil = "leet"
 * Output: 0
 * Explanation: All strings greater than or equal to s1 and smaller than or equal to s2 start with the
 * prefix "leet", therefore, there is not any good string.
 *
 * Example 3:
 *
 * Input: n = 2, s1 = "gx", s2 = "gz", evil = "x"
 * Output: 2
 *
 * Constraints:
 *
 * - s1.length == n
 *
 * - s2.length == n
 *
 * - s1 <= s2
 *
 * - 1 <= n <= 500
 *
 * - 1 <= evil.length <= 50
 *
 * - All strings consist of lowercase English letters.
 */
public class Solution1397_FindAllGoodStrings_Approach2 {
    private int MOD = (int)1e9 + 7;
    private String s1, s2, evil;
    private int n, m;
    private int[] computeLPS(String evil) {
        int[] lps = new int[m];
        int len = 0;
        for (int i=1; i<m; i++) {
            while (len>0 && evil.charAt(i)!=evil.charAt(len)) {
                len = lps[len-1];
            }
            if (evil.charAt(i)==evil.charAt(len)) len += 1;
            lps[i] = len;
        }
        return lps;
    }
    private int dfs(int strIdx, int evilIdx, boolean prefixS1, boolean prefixS2, int[] lps, int[][][][] dp) {
        if (evilIdx==m) return 0;
        if (strIdx==n) return 1;
        int p1 = (prefixS1) ? 1 : 0;
        int p2 = (prefixS2) ? 1 : 0;
        if (dp[strIdx][evilIdx][p1][p2]>0) return dp[strIdx][evilIdx][p1][p2];
        char from = (prefixS1) ? s1.charAt(strIdx) : 'a';
        char to = (prefixS2) ? s2.charAt(strIdx) : 'z';
        int count = 0;
        for (char c=from; c<=to; c++) {
            int nextEvilIdx = evilIdx;
            while (nextEvilIdx>0 && evil.charAt(nextEvilIdx)!=c) {
                nextEvilIdx = lps[nextEvilIdx-1];
            }
            if (evil.charAt(nextEvilIdx)==c) nextEvilIdx += 1;
            boolean nextPrefixS1 = prefixS1 && c==s1.charAt(strIdx);
            boolean nextPrefixS2 = prefixS2 && c==s2.charAt(strIdx);
            count = (count + dfs(strIdx+1, nextEvilIdx, nextPrefixS1, nextPrefixS2, lps, dp)) % MOD;
        }
        dp[strIdx][evilIdx][p1][p2] = count;
        return count;
    }
    public int findGoodStrings(int n, String s1, String s2, String evil) {
        this.n = n;
        this.s1 = s1;
        this.s2 = s2;
        this.evil = evil;
        this.m = evil.length();
        int[] lps = computeLPS(evil);
        int[][][][] dp = new int[n+1][m+1][2][2]; // n - s1/s2, m - evil, 2 - prefix1, 2 - prefix2
        return dfs(0, 0, true, true, lps, dp);
    }
}
