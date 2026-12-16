package leetcode.trees.lc_3575_maximum_good_subtree_score.java;

// Problem: Maximum Good Subtree Score
// Approach 3/3: Explained line by line like to a kid || 12ms only , top 1% beats 98.39 || Java Solution
// Source: https://leetcode.com/problems/maximum-good-subtree-score/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3575 - Maximum Good Subtree Score (Hard)
 *
 * You are given an undirected tree rooted at node 0 with n nodes numbered from 0 to n - 1. Each node i has
 * an integer value vals[i], and its parent is given by par[i].
 *
 * A subset of nodes within the subtree of a node is called good if every digit from 0 to 9 appears at most
 * once in the decimal representation of the values of the selected nodes.
 *
 * The score of a good subset is the sum of the values of its nodes.
 *
 * Define an array maxScore of length n, where maxScore[u] represents the maximum possible sum of values of
 * a good subset of nodes that belong to the subtree rooted at node u, including u itself and all its
 * descendants.
 *
 * Return the sum of all values in maxScore.
 *
 * Since the answer may be large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: vals = [2,3], par = [-1,0]
 *
 * Output: 8
 *
 * Explanation:
 *
 * - The subtree rooted at node 0 includes nodes {0, 1}. The subset {2, 3} is good as the digits 2 and 3
 * appear only once. The score of this subset is 2 + 3 = 5.
 *
 * - The subtree rooted at node 1 includes only node {1}. The subset {3} is good. The score of this subset is 3.
 *
 * - The maxScore array is [5, 3], and the sum of all values in maxScore is 5 + 3 = 8. Thus, the answer is 8.
 *
 * Example 2:
 *
 * Input: vals = [1,5,2], par = [-1,0,0]
 *
 * Output: 15
 *
 * Explanation:
 *
 * - The subtree rooted at node 0 includes nodes {0, 1, 2}. The subset {1, 5, 2} is good as the digits 1, 5
 * and 2 appear only once. The score of this subset is 1 + 5 + 2 = 8.
 *
 * - The subtree rooted at node 1 includes only node {1}. The subset {5} is good. The score of this subset is 5.
 *
 * - The subtree rooted at node 2 includes only node {2}. The subset {2} is good. The score of this subset is 2.
 *
 * - The maxScore array is [8, 5, 2], and the sum of all values in maxScore is 8 + 5 + 2 = 15. Thus, the
 * answer is 15.
 *
 * Example 3:
 *
 * Input: vals = [34,1,2], par = [-1,0,1]
 *
 * Output: 42
 *
 * Explanation:
 *
 * - The subtree rooted at node 0 includes nodes {0, 1, 2}. The subset {34, 1, 2} is good as the digits 3,
 * 4, 1 and 2 appear only once. The score of this subset is 34 + 1 + 2 = 37.
 *
 * - The subtree rooted at node 1 includes node {1, 2}. The subset {1, 2} is good as the digits 1 and 2
 * appear only once. The score of this subset is 1 + 2 = 3.
 *
 * - The subtree rooted at node 2 includes only node {2}. The subset {2} is good. The score of this subset is 2.
 *
 * - The maxScore array is [37, 3, 2], and the sum of all values in maxScore is 37 + 3 + 2 = 42. Thus, the
 * answer is 42.
 *
 * Example 4:
 *
 * Input: vals = [3,22,5], par = [-1,0,1]
 *
 * Output: 18
 *
 * Explanation:
 *
 * - The subtree rooted at node 0 includes nodes {0, 1, 2}. The subset {3, 22, 5} is not good, as digit 2
 * appears twice. Therefore, the subset {3, 5} is valid. The score of this subset is 3 + 5 = 8.
 *
 * - The subtree rooted at node 1 includes nodes {1, 2}. The subset {22, 5} is not good, as digit 2 appears
 * twice. Therefore, the subset {5} is valid. The score of this subset is 5.
 *
 * - The subtree rooted at node 2 includes {2}. The subset {5} is good. The score of this subset is 5.
 *
 * - The maxScore array is [8, 5, 5], and the sum of all values in maxScore is 8 + 5 + 5 = 18. Thus, the
 * answer is 18.
 *
 * Constraints:
 *
 * - 1 <= n == vals.length <= 500
 *
 * - 1 <= vals[i] <= 10^9
 *
 * - par.length == n
 *
 * - par[0] == -1
 *
 * - 0 <= par[i] < n for i in [1, n - 1]
 *
 * - The input is generated such that the parent array par represents a valid tree.
 */
public class Solution3575_MaximumGoodSubtreeScore_Approach3 {
    static int mod = (int)1e9 + 7;
    public int goodSubtreeSum(int[] vals, int[] par) {

        int n = par.length;
        List<Integer>[] graph = new ArrayList[n];
        Arrays.setAll(graph, i -> new ArrayList<>());
        for (int i = 1; i < n; i++) 
            graph[par[i]].add(i);

        long[] result = new long[n];
        dfs(vals, graph, 0, result, new int[n]);
        
        long ans = 0;
        for (long x : result) 
            ans += x;
            
        
        return (int) (ans % mod);
    }

    private long[] dfs(int[] vals, List<Integer>[] graph, int u, long[] res, int[] count) {
        count[u]++;
        long[] dp = null;
        int max = 0;
        int maxI = -1;
        for (int v : graph[u]) {
            long[] j = dfs(vals, graph, v, res, count);
            count[u] += count[v];
            if (count[v] > max) {
                max = count[v];
                dp = j;
                maxI = v;
            }
        }
        if (null == dp) 
            dp = new long[1024];

        int state = getMask(vals[u]);
        if (state >= 0) {
            int init = dp.length - 1 - state;
            for (int i = init; i > 0; i = (i - 1) & init) 
                dp[i | state] = Math.max(dp[i | state], dp[i] + vals[u]);
            
            dp[state] = Math.max(dp[state], vals[u]);
        }

        for (int v : graph[u]) {
            if (v != maxI) 
                update(vals, graph, v, dp);
        }

        res[u] = dp[dp.length - 1];
        return dp;
    }

    private int getMask(int x) {
        int mask = 0;
        for (int i = x; i > 0; i /= 10) {
            int j = i % 10;
            if ((mask & (1 << j)) != 0) 
                return -1;
            
            mask |= 1 << j;
        }
        return mask;
    }

    private void update(int[] vals, List<Integer>[] graph, int u, long[] dp) {
        int state = getMask(vals[u]);
        if (state >= 0) {
            int init = dp.length - 1 - state;
            for (int i = init; i > 0; i = (i - 1) & init) 
                dp[i | state] = Math.max(dp[i | state], dp[i] + vals[u]);
            
            dp[state] = Math.max(dp[state], vals[u]);
        }

        for (int v : graph[u]) 
            update(vals, graph, v, dp);
    }
}
