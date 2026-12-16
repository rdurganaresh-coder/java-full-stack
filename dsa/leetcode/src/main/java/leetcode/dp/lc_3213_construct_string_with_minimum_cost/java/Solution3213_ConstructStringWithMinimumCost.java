package leetcode.dp.lc_3213_construct_string_with_minimum_cost.java;

// Problem: Construct String with Minimum Cost
// Approach 1/1: 🚀 [Java] Optimal O(|target| * sqrt(L)) Aho-Corasick + DP | Beats 100% & Fixes TC 806 TLE
// Source: https://leetcode.com/problems/construct-string-with-minimum-cost/

import java.util.*;

import java.util.Arrays;

/**
 * [PROBLEM STATEMENT]
 * #3213 - Construct String with Minimum Cost (Hard)
 *
 * You are given a string target, an array of strings words, and an integer array costs, both arrays of the
 * same length.
 *
 * Imagine an empty string s.
 *
 * You can perform the following operation any number of times (including zero):
 *
 * - Choose an index i in the range [0, words.length - 1].
 *
 * - Append words[i] to s.
 *
 * - The cost of operation is costs[i].
 *
 * Return the minimum cost to make s equal to target. If it's not possible, return -1.
 *
 * Example 1:
 *
 * Input: target = "abcdef", words = ["abdef","abc","d","def","ef"], costs = [100,1,1,10,5]
 *
 * Output: 7
 *
 * Explanation:
 *
 * The minimum cost can be achieved by performing the following operations:
 *
 * - Select index 1 and append "abc" to s at a cost of 1, resulting in s = "abc".
 *
 * - Select index 2 and append "d" to s at a cost of 1, resulting in s = "abcd".
 *
 * - Select index 4 and append "ef" to s at a cost of 5, resulting in s = "abcdef".
 *
 * Example 2:
 *
 * Input: target = "aaaa", words = ["z","zz","zzz"], costs = [1,10,100]
 *
 * Output: -1
 *
 * Explanation:
 *
 * It is impossible to make s equal to target, so we return -1.
 *
 * Constraints:
 *
 * - 1 <= target.length <= 5 * 10^4
 *
 * - 1 <= words.length == costs.length <= 5 * 10^4
 *
 * - 1 <= words[i].length <= target.length
 *
 * - The total sum of words[i].length is less than or equal to 5 * 10^4.
 *
 * - target and words[i] consist only of lowercase English letters.
 *
 * - 1 <= costs[i] <= 10^4
 */
public class Solution3213_ConstructStringWithMinimumCost {
    public int minimumCost(String target, String[] words, int[] costs) {
        int n = target.length();
        int maxNodes = 1;
        for (String w : words) maxNodes += w.length();

        int[][] next = new int[maxNodes + 1][26];
        int[] fail = new int[maxNodes + 1];
        int[] dictLink = new int[maxNodes + 1];
        int[] wordLen = new int[maxNodes + 1];
        int[] minCost = new int[maxNodes + 1];
        Arrays.fill(minCost, Integer.MAX_VALUE);

        int sz = 1;
        for (int i = 0; i < words.length; i++) {
            String w = words[i];
            int c = costs[i];
            int cur = 0;
            for (int j = 0; j < w.length(); j++) {
                int ch = w.charAt(j) - 'a';
                if (next[cur][ch] == 0) next[cur][ch] = sz++;
                cur = next[cur][ch];
            }
            wordLen[cur] = w.length();
            minCost[cur] = Math.min(minCost[cur], c);
        }

        int[] q = new int[sz];
        int head = 0, tail = 0;
        for (int c = 0; c < 26; c++) {
            if (next[0][c] != 0) q[tail++] = next[0][c];
        }

        while (head < tail) {
            int u = q[head++];
            int f = fail[u];
            dictLink[u] = (minCost[f] != Integer.MAX_VALUE) ? f : dictLink[f];

            for (int c = 0; c < 26; c++) {
                int v = next[u][c];
                if (v != 0) {
                    fail[v] = next[f][c];
                    q[tail++] = v;
                } else {
                    next[u][c] = next[f][c];
                }
            }
        }

        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        int cur = 0;
        for (int i = 0; i < n; i++) {
            cur = next[cur][target.charAt(i) - 'a'];
            for (int v = cur; v != 0; v = dictLink[v]) {
                if (minCost[v] != Integer.MAX_VALUE) {
                    int prev = (i + 1) - wordLen[v];
                    if (dp[prev] != Integer.MAX_VALUE) {
                        dp[i + 1] = Math.min(dp[i + 1], dp[prev] + minCost[v]);
                    }
                }
            }
        }

        return dp[n] == Integer.MAX_VALUE ? -1 : dp[n];
    }
}
