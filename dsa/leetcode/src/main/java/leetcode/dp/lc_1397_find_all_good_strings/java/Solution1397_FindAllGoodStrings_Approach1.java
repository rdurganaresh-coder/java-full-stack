package leetcode.dp.lc_1397_find_all_good_strings.java;

// Problem: Find All Good Strings
// Approach 1/2: Character DP + KMP preprocessing (C++/Java)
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
public class Solution1397_FindAllGoodStrings_Approach1 {
    private static final int mod = 1_000_000_007;

    private long[][][][] memo;

    private long dfs(String s1, String s2, int n, int pos, int tightLow, int tightHigh, int matched,
            int[][] nextMatch) {
        if (matched == n)
            return 0L;

        if (pos == s1.length())
            return 1L;

        if (memo[pos][tightLow][tightHigh][matched] != -1)
            return memo[pos][tightLow][tightHigh][matched];

        long res = 0;

        for (char c = 'a'; c <= 'z'; c++) {
            if ((tightLow == 1 && c < s1.charAt(pos)) || (tightHigh == 1 && c > s2.charAt(pos)))
                continue;

            int nextTightLow = tightLow * (c == s1.charAt(pos) ? 1 : 0);
            int nextTightHigh = tightHigh * (c == s2.charAt(pos) ? 1 : 0);
            int nextMatched = nextMatch[matched][c - 'a'];

            res = (res + dfs(s1, s2, n, pos + 1, nextTightLow, nextTightHigh, nextMatched, nextMatch)) % mod;
        }

        memo[pos][tightLow][tightHigh][matched] = res;

        return res;
    }

    private int[][] buildTable(String evil) {
        int n = evil.length();
        int[] lps = buildLPS(evil);
        int[][] nextMatch = new int[n][26];

        for (int i = 0; i < n; i++)
            for (char c = 'a'; c <= 'z'; c++) {
                int j = i;

                while (j > 0 && evil.charAt(j) != c)
                    j = lps[j - 1];

                if (evil.charAt(j) == c)
                    j++;

                nextMatch[i][c - 'a'] = j;
            }

        return nextMatch;
    }

    private int[] buildLPS(String s) {
        int n = s.length(), len = 0;
        int[] lps = new int[n];

        for (int i = 1; i < n;) {
            if (s.charAt(i) == s.charAt(len))
                lps[i++] = ++len;

            else {
                if (len != 0)
                    len = lps[len - 1];

                else
                    lps[i++] = 0;
            }
        }

        return lps;
    }

    public int findGoodStrings(int n, String s1, String s2, String evil) {
        memo = new long[501][2][2][51];

        for (long[][][] a : memo)
            for (long[][] b : a)
                for (long[] c : b)
                    Arrays.fill(c, -1);

        int[][] nextMatch = buildTable(evil);

        return (int) dfs(s1, s2, evil.length(), 0, 1, 1, 0, nextMatch);
    }
}
