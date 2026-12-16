package leetcode.graphs.lc_3530_maximum_profit_from_valid_topological_order_in_dag.java;

// Problem: Maximum Profit from Valid Topological Order in DAG
// Approach 2/3: Bottom up Bitmask DP + Marking necessary predecessor/prereq masks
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
public class Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach2 {
    public int maxProfit(int n, int[][] edges, int[] score) {
        //shouldn't greedy work here as can always choose smallest score available topologically first to save larger for the end, as not forced to go down chosen branches, just unlocks
        //only reason would want to defy is maybe to unlock a branch early, but would only want to reach early if it has a low score
        //so a not greedy case would have something like Node(Score 8) --> node [score 1]    Node(score 5) greedy 5*1 + 8*2 + 3 = 24, vs 8*1 + 1*2 + 5*3 = 25

        //maybe dp then, let dp[mask] = the max score with all nodes marked by mask processed, and not marked unprocessed. for every mask of processed, 
        //the processed will unlock a set of unprocessed to allow, so 

        int[] predMasks = new int[n]; //mark all necessary predecessors to process before node with masks
        for(int[] edge : edges) predMasks[edge[1]] |= (1 << edge[0]);

        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1); //fill all masks with -1 initially to denote impossible/uncalced
        dp[0] = 0;
        for(int mask = 1; mask < 1 << n; mask++) {
            int pos = Integer.bitCount(mask); //as the bit count gives bits processed so if i bits were processed then the last processed bit/node was in ith pos/idx
            for(int lastProcessed = 0; lastProcessed < n; lastProcessed++) {
                if((mask & (1 << lastProcessed)) == 0) continue; //skip values that aren't in the processed mask/set at all
                if((mask & predMasks[lastProcessed]) != predMasks[lastProcessed] || dp[mask & ~(1 << lastProcessed)] == -1) continue; 
                dp[mask] = Math.max(dp[mask], dp[mask & ~(1 << lastProcessed)] + pos*score[lastProcessed]);
            }
        }

        return dp[(1 << n)-1];
    }
}
