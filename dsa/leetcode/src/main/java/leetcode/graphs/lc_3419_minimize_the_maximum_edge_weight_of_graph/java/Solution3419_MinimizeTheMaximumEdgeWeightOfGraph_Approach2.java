package leetcode.graphs.lc_3419_minimize_the_maximum_edge_weight_of_graph.java;

// Problem: Minimize the Maximum Edge Weight of Graph
// Approach 2/3: Dijkstra - Reverse Everything 
// Source: https://leetcode.com/problems/minimize-the-maximum-edge-weight-of-graph/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3419 - Minimize the Maximum Edge Weight of Graph (Medium)
 *
 * You are given two integers, n and threshold, as well as a directed weighted graph of n nodes numbered
 * from 0 to n - 1. The graph is represented by a 2D integer array edges, where edges[i] = [A_i, B_i, W_i]
 * indicates that there is an edge going from node A_i to node B_i with weight W_i.
 *
 * You have to remove some edges from this graph (possibly none), so that it satisfies the following conditions:
 *
 * - Node 0 must be reachable from all other nodes.
 *
 * - The maximum edge weight in the resulting graph is minimized.
 *
 * - Each node has at most threshold outgoing edges.
 *
 * Return the minimum possible value of the maximum edge weight after removing the necessary edges. If it is
 * impossible for all conditions to be satisfied, return -1.
 *
 * Example 1:
 *
 * Input: n = 5, edges = [[1,0,1],[2,0,2],[3,0,1],[4,3,1],[2,1,1]], threshold = 2
 *
 * Output: 1
 *
 * Explanation:
 *
 * Remove the edge 2 -> 0. The maximum weight among the remaining edges is 1.
 *
 * Example 2:
 *
 * Input: n = 5, edges = [[0,1,1],[0,2,2],[0,3,1],[0,4,1],[1,2,1],[1,4,1]], threshold = 1
 *
 * Output: -1
 *
 * Explanation:
 *
 * It is impossible to reach node 0 from node 2.
 *
 * Example 3:
 *
 * Input: n = 5, edges = [[1,2,1],[1,3,3],[1,4,5],[2,3,2],[3,4,2],[4,0,1]], threshold = 1
 *
 * Output: 2
 *
 * Explanation:
 *
 * Remove the edges 1 -> 3 and 1 -> 4. The maximum weight among the remaining edges is 2.
 *
 * Example 4:
 *
 * Input: n = 5, edges = [[1,2,1],[1,3,3],[1,4,5],[2,3,2],[4,0,1]], threshold = 1
 *
 * Output: -1
 *
 * Constraints:
 *
 * - 2 <= n <= 10^5
 *
 * - 1 <= threshold <= n - 1
 *
 * - 1 <= edges.length <= min(10^5, n * (n - 1) / 2).
 *
 * - edges[i].length == 3
 *
 * - 0 <= A_i, B_i < n
 *
 * - A_i != B_i
 *
 * - 1 <= W_i <= 10^6
 *
 * - There may be multiple edges between a pair of nodes, but they must have unique weights.
 */
public class Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach2 {
    public int minMaxWeight(int n, int[][] e, int th) {
        List<int[]> g[] = new ArrayList[n];
        for(int i=0;i<n;i++)
            g[i]=new ArrayList<>();
        int[] cnt = new int[n];
        int[] vis = new int[n];
        for(int[] ed : e)
        {
            g[ed[1]].add(new int[]{ed[0],ed[2]});
        }
        for(int i=0;i<n;i++)
        {
            g[i].sort(Comparator.comparingInt(a -> a[1]));
        }
        int ans = 0;
        PriorityQueue<int[]> q = new PriorityQueue<>((q1,q2)->(q1[1]-q2[1]));
        q.add(new int[]{0,0});
        while(q.size() > 0)
        {
            int[] rem = q.poll();
            int node = rem[0];
            int wt = rem[1];
            if(vis[node] == 1 || cnt[node] >= th)
                continue;
            ++cnt[node];
            vis[node] = 1;
            ans = Math.max(ans,wt);
            for(int i=0;i<g[node].size();i++)
            {
                int[] nbr =  g[node].get(i);
                q.add(nbr);
            }
        }
        for(int i=0;i<n;i++)
            if(vis[i] == 0)
                return -1;
        return ans;
    }
}
