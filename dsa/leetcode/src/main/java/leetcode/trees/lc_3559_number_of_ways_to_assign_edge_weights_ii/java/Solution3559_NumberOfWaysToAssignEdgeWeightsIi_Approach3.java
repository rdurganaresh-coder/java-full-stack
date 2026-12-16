package leetcode.trees.lc_3559_number_of_ways_to_assign_edge_weights_ii.java;

// Problem: Number of Ways to Assign Edge Weights II
// Approach 3/3: 💯 Master Binary Lifting & LCA From Scratch | Brute Force → O(log N) Optimization with Detailed ex
// Source: https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3559 - Number of Ways to Assign Edge Weights II (Hard)
 *
 * There is an undirected tree with n nodes labeled from 1 to n, rooted at node 1. The tree is represented
 * by a 2D integer array edges of length n - 1, where edges[i] = [u_i, v_i] indicates that there is an edge
 * between nodes u_i and v_i.
 *
 * Initially, all edges have a weight of 0. You must assign each edge a weight of either 1 or 2.
 *
 * The cost of a path between any two nodes u and v is the total weight of all edges in the path connecting them.
 *
 * You are given a 2D integer array queries. For each queries[i] = [u_i, v_i], determine the number of ways
 * to assign weights to edges in the path such that the cost of the path between u_i and v_i is odd.
 *
 * Return an array answer, where answer[i] is the number of valid assignments for queries[i].
 *
 * Since the answer may be large, apply modulo 10^9 + 7 to each answer[i].
 *
 * Note: For each query, disregard all edges not in the path between node u_i and v_i.
 *
 * Example 1:
 *
 * Input: edges = [[1,2]], queries = [[1,1],[1,2]]
 *
 * Output: [0,1]
 *
 * Explanation:
 *
 * - Query [1,1]: The path from Node 1 to itself consists of no edges, so the cost is 0. Thus, the number of
 * valid assignments is 0.
 *
 * - Query [1,2]: The path from Node 1 to Node 2 consists of one edge (1 -> 2). Assigning weight 1 makes the
 * cost odd, while 2 makes it even. Thus, the number of valid assignments is 1.
 *
 * Example 2:
 *
 * Input: edges = [[1,2],[1,3],[3,4],[3,5]], queries = [[1,4],[3,4],[2,5]]
 *
 * Output: [2,1,4]
 *
 * Explanation:
 *
 * - Query [1,4]: The path from Node 1 to Node 4 consists of two edges (1 -> 3 and 3 -> 4). Assigning
 * weights (1,2) or (2,1) results in an odd cost. Thus, the number of valid assignments is 2.
 *
 * - Query [3,4]: The path from Node 3 to Node 4 consists of one edge (3 -> 4). Assigning weight 1 makes the
 * cost odd, while 2 makes it even. Thus, the number of valid assignments is 1.
 *
 * - Query [2,5]: The path from Node 2 to Node 5 consists of three edges (2 -> 1, 1 -> 3, and 3 -> 5).
 * Assigning (1,2,2), (2,1,2), (2,2,1), or (1,1,1) makes the cost odd. Thus, the number of valid assignments
 * is 4.
 *
 * Constraints:
 *
 * - 2 <= n <= 10^5
 *
 * - edges.length == n - 1
 *
 * - edges[i] == [u_i, v_i]
 *
 * - 1 <= queries.length <= 10^5
 *
 * - queries[i] == [u_i, v_i]
 *
 * - 1 <= u_i, v_i <= n
 *
 * - edges represents a valid tree.
 */
public class Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach3 {

    int[][] ancestors;
    int[] parent;
    int[] depth;
    boolean[] visited;

    public int lowestCommonAncestor(int n, int[][] edges, int u, int v) {

        parent = new int[n + 1];
        depth = new int[n + 1];
        visited = new boolean[n + 1];

        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0; i <= n; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            int a = edge[0];
            int b = edge[1];

            adj.get(a).add(b);
            adj.get(b).add(a);
        }

        parent[1] = 1;

        dfs(1, adj, 0);

        buildAncestors(parent, n);

        if(depth[u] > depth[v]){
            return LCA(u, v);
        }

        return LCA(v, u);
    }

    private void buildAncestors(int[] parent, int numNodes) {

        ancestors =
            new int[(int)(Math.log(numNodes) / Math.log(2)) + 1][numNodes + 1];

        int rows = ancestors.length;
        int cols = ancestors[0].length;

        for(int i = 0; i < cols; i++){
            ancestors[0][i] = parent[i];
        }

        for(int i = 1; i < rows; i++){
            for(int j = 1; j < cols; j++){
                ancestors[i][j] = ancestors[i - 1][ancestors[i - 1][j]];
            }
        }
    }

    private int LCA(int u, int v) {

        int diff = depth[u] - depth[v];

        int mask = 1;
        int idx = 0;

        while(mask <= diff){

            if((mask & diff) != 0){
                u = ancestors[idx][u];
            }

            mask <<= 1;
            idx++;
        }

        if(u == v){
            return u;
        }

        int maxJump = ancestors.length - 1;

        while(maxJump >= 0){

            if(ancestors[maxJump][u]
                != ancestors[maxJump][v]){

                u = ancestors[maxJump][u];
                v = ancestors[maxJump][v];
            }

            maxJump--;
        }

        return ancestors[0][u];
    }

    private void dfs(int node, List<List<Integer>> adj, int depthValue){

        visited[node] = true;
        depth[node] = depthValue;

        for(int child : adj.get(node)){
            if(visited[child]) continue;
            parent[child] = node;
            dfs(child, adj, depthValue + 1);
        }
    }

    public static void main(String[] args) {

        int[][] edges = {{1,2},{1,3},{2,4},{2,5},{4,8},{5,9},{3,6},{6,10},{10,12},{12,14},{14,15},{10,13},{3,7},
            {7,11}
        };

        Solution obj = new Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach3();

        System.out.println(
            obj.lowestCommonAncestor(15,edges,14,11)
        );

        // Output : 3
    }
}
