package leetcode.graphs.lc_3530_maximum_profit_from_valid_topological_order_in_dag.java;

// Problem: Maximum Profit from Valid Topological Order in DAG
// Approach 3/3: [Explained] Easy & concise solution
// Source: https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3530 - Maximum Profit from Valid Topological Order in DAG (Hard)
 *
 * You are given a Directed Acyclic Graph (DAG) with n nodes labeled from 0 to n - 1, represented by a 2D
 * array edges, where edges[i] = [u_i, v_i] indicates a directed edge from node u_i to v_i. Each node has an
 * associated score given in an array score, where score[i] represents the score of node i.
 *
 * You must process the nodes in a valid topological order. Each node is assigned a 1-based position in the
 * processing order.
 *
 * The profit is calculated by summing up the product of each node's score and its position in the ordering.
 *
 * Return the maximum possible profit achievable with an optimal topological order.
 *
 * A topological order of a DAG is a linear ordering of its nodes such that for every directed edge u -> v,
 * node u comes before v in the ordering.
 *
 * Example 1:
 *
 * Input: n = 2, edges = [[0,1]], score = [2,3]
 *
 * Output: 8
 *
 * Explanation:
 *
 * Node 1 depends on node 0, so a valid order is [0, 1].
 *
 * Node |
 * Processing Order |
 * Score |
 * Multiplier |
 * Profit Calculation |
 *
 * 0 |
 * 1st |
 * 2 |
 * 1 |
 * 2 x 1 = 2 |
 *
 * 1 |
 * 2nd |
 * 3 |
 * 2 |
 * 3 x 2 = 6 |
 *
 * The maximum total profit achievable over all valid topological orders is 2 + 6 = 8.
 *
 * Example 2:
 *
 * Input: n = 3, edges = [[0,1],[0,2]], score = [1,6,3]
 *
 * Output: 25
 *
 * Explanation:
 *
 * Nodes 1 and 2 depend on node 0, so the most optimal valid order is [0, 2, 1].
 *
 * Node |
 * Processing Order |
 * Score |
 * Multiplier |
 * Profit Calculation |
 *
 * 0 |
 * 1st |
 * 1 |
 * 1 |
 * 1 x 1 = 1 |
 *
 * 2 |
 * 2nd |
 * 3 |
 * 2 |
 * 3 x 2 = 6 |
 *
 * 1 |
 * 3rd |
 * 6 |
 * 3 |
 * 6 x 3 = 18 |
 *
 * The maximum total profit achievable over all valid topological orders is 1 + 6 + 18 = 25.
 *
 * Constraints:
 *
 * - 1 <= n == score.length <= 22
 *
 * - 1 <= score[i] <= 10^5
 *
 * - 0 <= edges.length <= n * (n - 1) / 2
 *
 * - edges[i] == [u_i, v_i] denotes a directed edge from u_i to v_i.
 *
 * - 0 <= u_i, v_i < n
 *
 * - u_i != v_i
 *
 * - The input graph is guaranteed to be a DAG.
 *
 * - There are no duplicate edges.
 */
public class Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach3 {
    int[] dp;
    int n;
    List<List<Integer>> adjList;
    int[] score;
    public int maxProfit(int n, int[][] edges, int[] score) {
        this.n = n;
        this.score = score;
        adjList = new ArrayList<>();
        int[] indegree = new int[n];
        for (int i = 0; i < n; i++) adjList.add(new ArrayList<>());
        for (int[] edge : edges) {
            adjList.get(edge[0]).add(edge[1]);
            indegree[edge[1]]++;
        }
        dp = new int[1 << n];
        Arrays.fill(dp, -1);

        return solve(0, indegree, new ArrayList<>());
    }

    int solve(int mask, int[] indegree, List<Integer> visitOrder) {
        if (mask == (1 << n) - 1) {
            // We visited all the nodes, there's nothing else to do.
            // return 0 as the max score starting from this state.
            return 0;
        }
        if (dp[mask] != -1) return dp[mask];

        int ans = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0 && (mask & (1 << i)) == 0) {
                // try visiting i
                int newMask = mask | 1 << i;
                visitOrder.add(i);
                for (int edge: adjList.get(i)) indegree[edge]--;
                int scoreFromVisit = score[i] * (Integer.bitCount(mask) + 1);
                ans = Math.max(ans, scoreFromVisit + solve(newMask, indegree, visitOrder));
                // backtrack the state not to affect the rest of the computations
                visitOrder.removeLast();
                for (int edge: adjList.get(i)) {
                    indegree[edge]++;
                }
            }
        }
        dp[mask] = ans;
        return ans;
    }
}
