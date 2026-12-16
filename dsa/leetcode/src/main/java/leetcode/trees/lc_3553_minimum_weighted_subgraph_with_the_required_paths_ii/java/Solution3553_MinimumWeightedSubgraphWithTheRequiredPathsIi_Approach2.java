package leetcode.trees.lc_3553_minimum_weighted_subgraph_with_the_required_paths_ii.java;

// Problem: Minimum Weighted Subgraph With the Required Paths II
// Approach 2/3: Straight forward approach | Beats 71.72% solutions
// Source: https://leetcode.com/problems/minimum-weighted-subgraph-with-the-required-paths-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3553 - Minimum Weighted Subgraph With the Required Paths II (Hard)
 *
 * You are given an undirected weighted tree with n nodes, numbered from 0 to n - 1. It is represented by a
 * 2D integer array edges of length n - 1, where edges[i] = [u_i, v_i, w_i] indicates that there is an edge
 * between nodes u_i and v_i with weight w_i.
 *
 * Additionally, you are given a 2D integer array queries, where queries[j] = [src1_j, src2_j, dest_j].
 *
 * Return an array answer of length equal to queries.length, where answer[j] is the minimum total weight of
 * a subtree such that it is possible to reach dest_j from both src1_j and src2_j using edges in this
 * subtree.
 *
 * A subtree here is any connected subset of nodes and edges of the original tree forming a valid tree.
 *
 * Example 1:
 *
 * Input: edges = [[0,1,2],[1,2,3],[1,3,5],[1,4,4],[2,5,6]], queries = [[2,3,4],[0,2,5]]
 *
 * Output: [12,11]
 *
 * Explanation:
 *
 * The blue edges represent one of the subtrees that yield the optimal answer.
 *
 * -
 *
 * answer[0]: The total weight of the selected subtree that ensures a path from src1 = 2 and src2 = 3 to
 * dest = 4 is 3 + 5 + 4 = 12.
 *
 * -
 *
 * answer[1]: The total weight of the selected subtree that ensures a path from src1 = 0 and src2 = 2 to
 * dest = 5 is 2 + 3 + 6 = 11.
 *
 * Example 2:
 *
 * Input: edges = [[1,0,8],[0,2,7]], queries = [[0,1,2]]
 *
 * Output: [15]
 *
 * Explanation:
 *
 * - answer[0]: The total weight of the selected subtree that ensures a path from src1 = 0 and src2 = 1 to
 * dest = 2 is 8 + 7 = 15.
 *
 * Constraints:
 *
 * - 3 <= n <= 10^5
 *
 * - edges.length == n - 1
 *
 * - edges[i].length == 3
 *
 * - 0 <= u_i, v_i < n
 *
 * - 1 <= w_i <= 10^4
 *
 * - 1 <= queries.length <= 10^5
 *
 * - queries[j].length == 3
 *
 * - 0 <= src1_j, src2_j, dest_j < n
 *
 * - src1_j, src2_j, and dest_j are pairwise distinct.
 *
 * - The input is generated such that edges represents a valid tree.
 */
public class Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach2 {
    public int[] minimumWeight(int[][] edges, int[][] queries) {

        //prepare adjcency list
        List<List<int[]>> adj = new ArrayList<>();
        int n = edges.length + 1;
        for(int i=0;i<n;i++) {
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<n-1;i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            int w = edges[i][2];
            adj.get(u).add(new int[]{v,w});
            adj.get(v).add(new int[]{u,w});
        }
        //group queries by vertex so that we only process queries relevant to current vertex 
        List<List<int[]>> queries_by_vertex = new ArrayList<>();
        for(int i=0;i<n;i++) {
            queries_by_vertex.add(new ArrayList<>());
        }
        for(int i=0;i<queries.length;i++) {
            int s1 = queries[i][0];
            int s2 = queries[i][1];
            int s3 = queries[i][2];
            queries_by_vertex.get(s1).add(new int[]{s2,s3,i});
            queries_by_vertex.get(s2).add(new int[]{s3,s1,i});
            queries_by_vertex.get(s3).add(new int[]{s1,s2,i});
        }
        //initialise parent , size, visited , ancester, distance and answer
        int[] parent = new int[n];
        int[] size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
        boolean[] visited = new boolean[n];
        int[] ancester = new int[n];
        for (int i = 0; i < n; i++) {
            ancester[i] = i;
        }
        int[] dist = new int[n];
        int[] answer = new int[queries.length];
        //start dfs
        dfs(0,-1,adj,visited,ancester,dist,answer,parent,size,queries_by_vertex);
        return answer;
    }

    //implement union find 
    private int find(int p, int[] parent) {
        if (p != parent[p]) {
            parent[p] = find(parent[p],parent);
        }
        return parent[p];
    }

    private int union(int[] parent, int[] size, int a, int b) {
        a = find(a,parent);
        b = find(b,parent);
        if (a == b) return a;
        if (size[a] < size[b]) {
            int tmp = a; a = b; b = tmp;
        }
        parent[b] = a;
        size[a] += size[b];
        return a;
    }

    //implemnt dfs with distance and ancestor
    private void dfs(int node,int parentNode, List<List<int[]>> adj, boolean[] visited, int[] ancester, int[] dist, int[] answer, int[] parent, int[] size, List<List<int[]>> queries_by_vertex) {
        visited[node] = true;

        //process queries
        for(int[] q: queries_by_vertex.get(node)) {
            int a=q[0];
            int b=q[1];
            int index=q[2];

            answer[index] += dist[node];

            if(visited[a]) {
                answer[index] -= dist[ancester[find(a,parent)]];
            } 

            if(visited[b]) {
                answer[index] -= dist[ancester[find(b,parent)]];
            } 
        }

        //traverse neighbours
        for(int[] neigh: adj.get(node)) {
            int u = neigh[0];
            int w = neigh[1];
            if(u==parentNode) continue;
            dist[u] = dist[node]+w;
            dfs(u,node,adj,visited,ancester,dist,answer,parent,size,queries_by_vertex);

            //union current node and child subtree
            int newHead = union(parent,size,node,u);
            ancester[newHead] =node;
        }

    }

}
